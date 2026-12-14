package com.workshop.repair.web;

import com.workshop.repair.application.TicketApplicationService;
import com.workshop.repair.domain.model.RepairTicket;
import com.workshop.repair.domain.model.TicketPriority;
import com.workshop.repair.domain.model.TicketStatus;
import com.workshop.repair.web.dto.CreateTicketRequest;
import com.workshop.repair.web.dto.TicketResponse;
import com.workshop.repair.web.dto.UpdateTicketStatusRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketApplicationService ticketApplicationService;
    private final TicketMapper ticketMapper;

    public TicketController(TicketApplicationService ticketApplicationService, TicketMapper ticketMapper) {
        this.ticketApplicationService = ticketApplicationService;
        this.ticketMapper = ticketMapper;
    }

    @PostMapping
    public ResponseEntity<TicketResponse> createTicket(@Valid @RequestBody CreateTicketRequest request) {
        RepairTicket created = ticketApplicationService.createTicket(
                request.deviceName(),
                request.issueDescription(),
                request.priority()
        );
        TicketResponse response = ticketMapper.toResponse(created);
        URI location = URI.create("/tickets/" + response.id());
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketResponse> getTicket(@PathVariable Long id) {
        RepairTicket ticket = ticketApplicationService.getTicket(id);
        return ResponseEntity.ok(ticketMapper.toResponse(ticket));
    }

    @GetMapping
    public ResponseEntity<List<TicketResponse>> listTickets(
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(required = false) TicketPriority priority
    ) {
        List<TicketResponse> tickets = ticketApplicationService.listTickets(status, priority).stream()
                .map(ticketMapper::toResponse)
                .toList();
        return ResponseEntity.ok(tickets);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TicketResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTicketStatusRequest request
    ) {
        RepairTicket updated = ticketApplicationService.changeStatus(
                id,
                request.status(),
                request.technicianId(),
                request.resolution()
        );
        return ResponseEntity.ok(ticketMapper.toResponse(updated));
    }
}
