package com.workshop.repair.application;

import com.workshop.repair.domain.model.TicketStatus;

import java.util.Map;

public record WorkloadReport(Map<TicketStatus, Long> byStatus, long overdueCount) {
}
