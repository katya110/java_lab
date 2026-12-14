package com.workshop.repair.web.dto;

import com.workshop.repair.domain.model.TicketStatus;

import java.util.Map;

public record WorkloadReportResponse(
        Map<TicketStatus, Long> byStatus,
        long overdueCount
) {
}
