package com.workshop.repair.web;

import com.workshop.repair.application.WorkloadReport;
import com.workshop.repair.application.WorkloadReportService;
import com.workshop.repair.web.dto.WorkloadReportResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final WorkloadReportService workloadReportService;
    private final TicketMapper ticketMapper;

    public ReportController(WorkloadReportService workloadReportService, TicketMapper ticketMapper) {
        this.workloadReportService = workloadReportService;
        this.ticketMapper = ticketMapper;
    }

    @GetMapping("/workload")
    public ResponseEntity<WorkloadReportResponse> getWorkload() {
        WorkloadReport report = workloadReportService.getWorkloadReport();
        return ResponseEntity.ok(ticketMapper.toWorkloadResponse(report));
    }
}
