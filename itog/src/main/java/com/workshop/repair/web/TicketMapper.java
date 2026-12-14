package com.workshop.repair.web;

import com.workshop.repair.application.WorkloadReport;
import com.workshop.repair.domain.model.RepairTicket;
import com.workshop.repair.web.dto.TicketResponse;
import com.workshop.repair.web.dto.WorkloadReportResponse;
import org.springframework.stereotype.Component;

@Component
public class TicketMapper {

    public TicketResponse toResponse(RepairTicket ticket) {
        return new TicketResponse(
                ticket.id(),
                ticket.deviceName(),
                ticket.issueDescription(),
                ticket.priority(),
                ticket.status(),
                ticket.receivedAt(),
                ticket.dueAt(),
                ticket.technicianId(),
                ticket.resolution()
        );
    }

    public WorkloadReportResponse toWorkloadResponse(WorkloadReport report) {
        return new WorkloadReportResponse(report.byStatus(), report.overdueCount());
    }
}
