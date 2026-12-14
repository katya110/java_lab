package com.workshop.repair;

import com.workshop.repair.domain.model.TicketPriority;
import com.workshop.repair.domain.model.TicketStatus;
import com.workshop.repair.web.dto.TicketResponse;
import com.workshop.repair.web.dto.WorkloadReportResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class TicketIntegrationTest {

    @DynamicPropertySource
    static void registerPostgresProperties(DynamicPropertyRegistry registry) {
        PostgresTestSupport.registerIsolatedDatabase(registry);
    }

    @Autowired
    private RestTestClient restTestClient;

    @Test
    void fullTicketLifecycleAndWorkloadReportWorkEndToEndOnPostgres() {
        TicketResponse created = restTestClient.post()
                .uri("/tickets")
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "deviceName": "ASUS ROG Zephyrus",
                          "issueDescription": "Overheating under load",
                          "priority": "URGENT"
                        }
                        """)
                .exchange()
                .expectStatus().isCreated()
                .expectHeader().exists("Location")
                .expectBody(TicketResponse.class)
                .returnResult()
                .getResponseBody();

        assertThat(created).isNotNull();
        assertThat(created.status()).isEqualTo(TicketStatus.RECEIVED);
        assertThat(created.priority()).isEqualTo(TicketPriority.URGENT);
        assertThat(Duration.between(created.receivedAt(), created.dueAt())).isEqualTo(Duration.ofHours(8));

        TicketResponse assigned = restTestClient.patch()
                .uri("/tickets/{id}/status", created.id())
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "status": "IN_PROGRESS",
                          "technicianId": 1
                        }
                        """)
                .exchange()
                .expectStatus().isOk()
                .expectBody(TicketResponse.class)
                .returnResult()
                .getResponseBody();

        assertThat(assigned).isNotNull();
        assertThat(assigned.status()).isEqualTo(TicketStatus.IN_PROGRESS);
        assertThat(assigned.technicianId()).isEqualTo(1L);

        TicketResponse ready = restTestClient.patch()
                .uri("/tickets/{id}/status", created.id())
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "status": "READY",
                          "resolution": "Cleaned heatsink and replaced thermal paste"
                        }
                        """)
                .exchange()
                .expectStatus().isOk()
                .expectBody(TicketResponse.class)
                .returnResult()
                .getResponseBody();

        assertThat(ready).isNotNull();
        assertThat(ready.status()).isEqualTo(TicketStatus.READY);
        assertThat(ready.technicianId()).isEqualTo(1L);
        assertThat(ready.resolution()).isEqualTo("Cleaned heatsink and replaced thermal paste");

        TicketResponse issued = restTestClient.patch()
                .uri("/tickets/{id}/status", created.id())
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "status": "ISSUED"
                        }
                        """)
                .exchange()
                .expectStatus().isOk()
                .expectBody(TicketResponse.class)
                .returnResult()
                .getResponseBody();

        assertThat(issued).isNotNull();
        assertThat(issued.status()).isEqualTo(TicketStatus.ISSUED);

        TicketResponse fetchedIssued = restTestClient.get()
                .uri("/tickets/{id}", created.id())
                .exchange()
                .expectStatus().isOk()
                .expectBody(TicketResponse.class)
                .returnResult()
                .getResponseBody();

        assertThat(fetchedIssued).isNotNull();
        assertThat(fetchedIssued.status()).isEqualTo(TicketStatus.ISSUED);
        assertThat(fetchedIssued.technicianId()).isEqualTo(1L);
        assertThat(fetchedIssued.receivedAt()).isEqualTo(created.receivedAt());
        assertThat(fetchedIssued.dueAt()).isEqualTo(created.dueAt());

        List<TicketResponse> urgentTickets = restTestClient.get()
                .uri("/tickets?priority=URGENT")
                .exchange()
                .expectStatus().isOk()
                .expectBody(new ParameterizedTypeReference<List<TicketResponse>>() {})
                .returnResult()
                .getResponseBody();

        assertThat(urgentTickets).isNotNull();
        assertThat(urgentTickets).extracting(TicketResponse::id).contains(created.id());

        WorkloadReportResponse workload = restTestClient.get()
                .uri("/reports/workload")
                .exchange()
                .expectStatus().isOk()
                .expectBody(WorkloadReportResponse.class)
                .returnResult()
                .getResponseBody();

        assertThat(workload).isNotNull();
        assertThat(workload.byStatus()).containsKeys(
                TicketStatus.RECEIVED,
                TicketStatus.IN_PROGRESS,
                TicketStatus.READY,
                TicketStatus.ISSUED
        );
        assertThat(workload.byStatus().get(TicketStatus.ISSUED)).isGreaterThanOrEqualTo(1L);
    }

    @Test
    void patchValidationAndErrorPrecedenceWorkEndToEndOnPostgres() {
        ProblemDetail invalidRequest = restTestClient.patch()
                .uri("/tickets/9999/status")
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "status": "IN_PROGRESS"
                        }
                        """)
                .exchange()
                .expectStatus().isBadRequest()
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON)
                .expectBody(ProblemDetail.class)
                .returnResult()
                .getResponseBody();

        assertThat(invalidRequest).isNotNull();
        assertThat(invalidRequest.getProperties()).containsEntry("code", "INVALID_REQUEST");

        ProblemDetail invalidTransition = restTestClient.patch()
                .uri("/tickets/2/status")
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "status": "IN_PROGRESS",
                          "technicianId": 9999
                        }
                        """)
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.CONFLICT)
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON)
                .expectBody(ProblemDetail.class)
                .returnResult()
                .getResponseBody();

        assertThat(invalidTransition).isNotNull();
        assertThat(invalidTransition.getProperties()).containsEntry("code", "INVALID_TRANSITION");

        ProblemDetail unknownTechnician = restTestClient.patch()
                .uri("/tickets/1/status")
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "status": "IN_PROGRESS",
                          "technicianId": 9999
                        }
                        """)
                .exchange()
                .expectStatus().isNotFound()
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON)
                .expectBody(ProblemDetail.class)
                .returnResult()
                .getResponseBody();

        assertThat(unknownTechnician).isNotNull();
        assertThat(unknownTechnician.getProperties()).containsEntry("code", "TECHNICIAN_NOT_FOUND");
    }
}
