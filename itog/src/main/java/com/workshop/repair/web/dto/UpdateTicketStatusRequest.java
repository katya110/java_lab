package com.workshop.repair.web.dto;

import com.workshop.repair.domain.model.TicketStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateTicketStatusRequest(
        @NotNull(message = "status is required")
        TicketStatus status,
        Long technicianId,
        String resolution
) {
}
