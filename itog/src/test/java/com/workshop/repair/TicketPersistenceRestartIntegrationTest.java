package com.workshop.repair;

import com.workshop.repair.domain.model.TicketStatus;
import com.workshop.repair.domain.repository.TechnicianRepository;
import com.workshop.repair.web.dto.TicketResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.context.WebApplicationContext;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class TicketPersistenceRestartIntegrationTest {

    @Test
    void preservesTechnicianStatusOriginalDueAtAndIdempotentDemoDataAcrossRestart() {
        PostgresTestSupport.DatabaseConfig db = PostgresTestSupport.createIsolatedDatabase();

        Long createdTicketId;
        Instant originalReceivedAt;
        Instant originalDueAt;

        try (ConfigurableApplicationContext firstContext = startContext(db, "8h")) {
            RestTestClient client = RestTestClient.bindToApplicationContext((WebApplicationContext) firstContext).build();

            TicketResponse created = client.post()
                    .uri("/tickets")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body("""
                            {
                              "deviceName": "Framework Laptop 16",
                              "issueDescription": "Display backlight flickers",
                              "priority": "URGENT"
                            }
                            """)
                    .exchange()
                    .expectStatus().isCreated()
                    .expectBody(TicketResponse.class)
                    .returnResult()
                    .getResponseBody();

            assertThat(created).isNotNull();
            createdTicketId = created.id();
            originalReceivedAt = created.receivedAt();
            originalDueAt = created.dueAt();
            assertThat(Duration.between(originalReceivedAt, originalDueAt)).isEqualTo(Duration.ofHours(8));

            TicketResponse assigned = client.patch()
                    .uri("/tickets/{id}/status", createdTicketId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body("""
                            {
                              "status": "IN_PROGRESS",
                              "technicianId": 2
                            }
                            """)
                    .exchange()
                    .expectStatus().isOk()
                    .expectBody(TicketResponse.class)
                    .returnResult()
                    .getResponseBody();

            assertThat(assigned).isNotNull();
            assertThat(assigned.status()).isEqualTo(TicketStatus.IN_PROGRESS);
            assertThat(assigned.technicianId()).isEqualTo(2L);
        }

        try (ConfigurableApplicationContext restartedContext = startContext(db, "4h")) {
            RestTestClient client = RestTestClient.bindToApplicationContext((WebApplicationContext) restartedContext).build();

            TicketResponse reloaded = client.get()
                    .uri("/tickets/{id}", createdTicketId)
                    .exchange()
                    .expectStatus().isOk()
                    .expectBody(TicketResponse.class)
                    .returnResult()
                    .getResponseBody();

            assertThat(reloaded).isNotNull();
            assertThat(reloaded.status()).isEqualTo(TicketStatus.IN_PROGRESS);
            assertThat(reloaded.technicianId()).isEqualTo(2L);
            assertThat(reloaded.receivedAt()).isEqualTo(originalReceivedAt);
            assertThat(reloaded.dueAt()).isEqualTo(originalDueAt);

            List<TicketResponse> allTickets = client.get()
                    .uri("/tickets")
                    .exchange()
                    .expectStatus().isOk()
                    .expectBody(new ParameterizedTypeReference<List<TicketResponse>>() {})
                    .returnResult()
                    .getResponseBody();

            assertThat(allTickets).isNotNull().hasSize(4);
            assertThat(restartedContext.getBean(TechnicianRepository.class).findAll()).hasSize(2);
        }
    }

    private ConfigurableApplicationContext startContext(PostgresTestSupport.DatabaseConfig db, String urgentSla) {
        return new SpringApplicationBuilder(RepairServiceApplication.class)
                .run(
                        "--server.port=0",
                        "--spring.datasource.url=" + db.jdbcUrl(),
                        "--spring.datasource.username=" + db.username(),
                        "--spring.datasource.password=" + db.password(),
                        "--spring.sql.init.mode=always",
                        "--repair.sla.normal=48h",
                        "--repair.sla.urgent=" + urgentSla
                );
    }
}
