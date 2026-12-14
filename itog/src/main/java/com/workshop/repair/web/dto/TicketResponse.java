package com.workshop.repair.web.dto;

import com.workshop.repair.domain.model.TicketPriority;
import com.workshop.repair.domain.model.TicketStatus;

import java.time.Instant;

public record TicketResponse(
        Long id,
        String deviceName,
        String issueDescription,
        TicketPriority priority,
        TicketStatus status,
        Instant receivedAt,
        Instant dueAt,
        Long technicianId,
        String resolution
) {
}
