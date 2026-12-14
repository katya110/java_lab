package com.workshop.repair.application;

import com.workshop.repair.domain.exception.InvalidRequestException;
import com.workshop.repair.domain.exception.InvalidTransitionException;
import com.workshop.repair.domain.exception.TechnicianNotFoundException;
import com.workshop.repair.domain.exception.TicketNotFoundException;
import com.workshop.repair.domain.model.RepairTicket;
import com.workshop.repair.domain.model.TicketPriority;
import com.workshop.repair.domain.model.TicketStatus;
import com.workshop.repair.domain.repository.TechnicianRepository;
import com.workshop.repair.domain.repository.TicketRepository;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class TicketApplicationService {

    private static final Comparator<RepairTicket> QUEUE_ORDER = Comparator
            .comparingInt((RepairTicket ticket) -> ticket.priority() == TicketPriority.URGENT ? 0 : 1)
            .thenComparing(RepairTicket::receivedAt)
            .thenComparing(RepairTicket::id);

    private final TicketRepository ticketRepository;
    private final TechnicianRepository technicianRepository;
    private final Clock clock;
    private final SlaSettings slaSettings;

    public TicketApplicationService(
            TicketRepository ticketRepository,
            TechnicianRepository technicianRepository,
            Clock clock,
            SlaSettings slaSettings
    ) {
        this.ticketRepository = Objects.requireNonNull(ticketRepository, "ticketRepository must not be null");
        this.technicianRepository = Objects.requireNonNull(technicianRepository, "technicianRepository must not be null");
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
        this.slaSettings = Objects.requireNonNull(slaSettings, "slaSettings must not be null");
    }

    public RepairTicket createTicket(String deviceName, String issueDescription, TicketPriority priority) {
        TicketPriority resolvedPriority = priority != null ? priority : TicketPriority.NORMAL;
        Instant receivedAt = Instant.now(clock);
        Duration slaDuration = slaSettings.forPriority(resolvedPriority);
        Long id = ticketRepository.nextId();
        RepairTicket ticket = RepairTicket.create(
                id,
                deviceName,
                issueDescription,
                resolvedPriority,
                receivedAt,
                slaDuration
        );
        return ticketRepository.save(ticket);
    }

    public RepairTicket getTicket(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));
    }

    public List<RepairTicket> listTickets(TicketStatus status, TicketPriority priority) {
        return ticketRepository.findAll().stream()
                .filter(ticket -> status == null || ticket.status() == status)
                .filter(ticket -> priority == null || ticket.priority() == priority)
                .sorted(QUEUE_ORDER)
                .toList();
    }

    public RepairTicket changeStatus(
            Long id,
            TicketStatus targetStatus,
            Long technicianId,
            String resolution
    ) {
        validateTransitionParameters(targetStatus, technicianId, resolution);

        RepairTicket existing = ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));
        existing.ensureCanTransitionTo(targetStatus);

        if (targetStatus == TicketStatus.IN_PROGRESS && !technicianRepository.existsById(technicianId)) {
            throw new TechnicianNotFoundException(technicianId);
        }

        return ticketRepository.updateAtomically(id, current -> switch (targetStatus) {
            case IN_PROGRESS -> current.assignTechnician(technicianId);
            case READY -> current.completeRepair(resolution);
            case ISSUED -> current.issue();
            case RECEIVED -> throw new InvalidTransitionException(current.status(), targetStatus);
        });
    }

    private void validateTransitionParameters(TicketStatus targetStatus, Long technicianId, String resolution) {
        if (targetStatus == null) {
            throw new InvalidRequestException("status is required");
        }
        if (targetStatus == TicketStatus.IN_PROGRESS && technicianId == null) {
            throw new InvalidRequestException("technicianId is required when status is IN_PROGRESS");
        }
        if (targetStatus == TicketStatus.READY && (resolution == null || resolution.isBlank())) {
            throw new InvalidRequestException("resolution is required when status is READY");
        }
    }
}
