package com.workshop.repair.web;

import com.workshop.repair.application.TicketApplicationService;
import com.workshop.repair.domain.exception.InvalidTransitionException;
import com.workshop.repair.domain.exception.TechnicianNotFoundException;
import com.workshop.repair.domain.exception.TicketNotFoundException;
import com.workshop.repair.domain.model.RepairTicket;
import com.workshop.repair.domain.model.TicketPriority;
import com.workshop.repair.domain.model.TicketStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Duration;
import java.time.Instant;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TicketController.class)
@Import(TicketMapper.class)
class TicketControllerWebTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TicketApplicationService ticketApplicationService;

    @Test
    void postTicketsReturns201BodyAndLocationHeader() throws Exception {
        Instant receivedAt = Instant.parse("2026-05-01T10:00:00Z");
        RepairTicket ticket = RepairTicket.create(
                42L,
                "ThinkPad X1",
                "Keyboard backlight dead",
                TicketPriority.URGENT,
                receivedAt,
                Duration.ofHours(8)
        );
        when(ticketApplicationService.createTicket("ThinkPad X1", "Keyboard backlight dead", TicketPriority.URGENT))
                .thenReturn(ticket);

        mockMvc.perform(post("/tickets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "deviceName": "ThinkPad X1",
                                  "issueDescription": "Keyboard backlight dead",
                                  "priority": "URGENT"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/tickets/42"))
                .andExpect(jsonPath("$.id").value(42))
                .andExpect(jsonPath("$.deviceName").value("ThinkPad X1"))
                .andExpect(jsonPath("$.priority").value("URGENT"))
                .andExpect(jsonPath("$.status").value("RECEIVED"))
                .andExpect(jsonPath("$.dueAt").value("2026-05-01T18:00:00Z"));
    }

    @Test
    void patchStatusReturns200AndUpdatedTicket() throws Exception {
        Instant receivedAt = Instant.parse("2026-05-01T10:00:00Z");
        RepairTicket assigned = RepairTicket.create(
                7L,
                "Nintendo Switch",
                "Joy-Con drift",
                TicketPriority.NORMAL,
                receivedAt,
                Duration.ofHours(48)
        ).assignTechnician(1L);

        when(ticketApplicationService.changeStatus(7L, TicketStatus.IN_PROGRESS, 1L, null))
                .thenReturn(assigned);

        mockMvc.perform(patch("/tickets/7/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "status": "IN_PROGRESS",
                                  "technicianId": 1
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"))
                .andExpect(jsonPath("$.technicianId").value(1));
    }

    @Test
    void postTicketsWithBlankDeviceNameReturns400ProblemDetails() throws Exception {
        mockMvc.perform(post("/tickets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "deviceName": "   ",
                                  "issueDescription": "Broken screen"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.code").value("INVALID_REQUEST"));
    }

    @Test
    void patchStatusWithUnknownPriorityOrInvalidEnumReturns400ProblemDetails() throws Exception {
        mockMvc.perform(post("/tickets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "deviceName": "Phone",
                                  "issueDescription": "Cracked glass",
                                  "priority": "CRITICAL"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.code").value("INVALID_REQUEST"));
    }

    @Test
    void patchStatusWhenTicketNotFoundReturns404TicketNotFound() throws Exception {
        when(ticketApplicationService.changeStatus(999L, TicketStatus.ISSUED, null, null))
                .thenThrow(new TicketNotFoundException(999L));

        mockMvc.perform(patch("/tickets/999/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "status": "ISSUED"
                                }
                                """))
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.code").value("TICKET_NOT_FOUND"));
    }

    @Test
    void patchStatusWhenTechnicianNotFoundReturns404TechnicianNotFound() throws Exception {
        when(ticketApplicationService.changeStatus(1L, TicketStatus.IN_PROGRESS, 777L, null))
                .thenThrow(new TechnicianNotFoundException(777L));

        mockMvc.perform(patch("/tickets/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "status": "IN_PROGRESS",
                                  "technicianId": 777
                                }
                                """))
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.code").value("TECHNICIAN_NOT_FOUND"));
    }

    @Test
    void patchStatusWhenTransitionInvalidReturns409InvalidTransition() throws Exception {
        when(ticketApplicationService.changeStatus(1L, TicketStatus.READY, null, "Done"))
                .thenThrow(new InvalidTransitionException(TicketStatus.RECEIVED, TicketStatus.READY));

        mockMvc.perform(patch("/tickets/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "status": "READY",
                                  "resolution": "Done"
                                }
                                """))
                .andExpect(status().isConflict())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.code").value("INVALID_TRANSITION"));
    }
}
