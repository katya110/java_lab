package com.workshop.repair;

import com.workshop.repair.web.dto.TicketResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "repair.sla.urgent=4h"
)
@AutoConfigureRestTestClient
class SlaOverrideIntegrationTest {

    @DynamicPropertySource
    static void registerPostgresProperties(DynamicPropertyRegistry registry) {
        PostgresTestSupport.registerIsolatedDatabase(registry);
    }

    @Autowired
    private RestTestClient restTestClient;

    @Test
    void overriddenUrgentSlaAppliesToNewlyCreatedUrgentTicketWhileNormalRemains48Hours() {
        TicketResponse urgentTicket = restTestClient.post()
                .uri("/tickets")
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "deviceName": "iPad Pro",
                          "issueDescription": "USB-C port loose",
                          "priority": "URGENT"
                        }
                        """)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(TicketResponse.class)
                .returnResult()
                .getResponseBody();

        assertThat(urgentTicket).isNotNull();
        assertThat(Duration.between(urgentTicket.receivedAt(), urgentTicket.dueAt()))
                .isEqualTo(Duration.ofHours(4));

        TicketResponse normalTicket = restTestClient.post()
                .uri("/tickets")
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "deviceName": "Kindle Paperwhite",
                          "issueDescription": "Battery drains fast"
                        }
                        """)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(TicketResponse.class)
                .returnResult()
                .getResponseBody();

        assertThat(normalTicket).isNotNull();
        assertThat(Duration.between(normalTicket.receivedAt(), normalTicket.dueAt()))
                .isEqualTo(Duration.ofHours(48));
    }
}
