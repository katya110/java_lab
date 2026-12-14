package com.workshop.repair.application;

import com.workshop.repair.domain.model.RepairTicket;
import com.workshop.repair.domain.model.TicketStatus;
import com.workshop.repair.domain.repository.TicketRepository;

import java.time.Clock;
import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class WorkloadReportService {

    private final TicketRepository ticketRepository;
    private final Clock clock;

    public WorkloadReportService(TicketRepository ticketRepository, Clock clock) {
        this.ticketRepository = Objects.requireNonNull(ticketRepository, "ticketRepository must not be null");
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
    }

    public WorkloadReport getWorkloadReport() {
        List<RepairTicket> tickets = ticketRepository.findAll();
        Instant now = Instant.now(clock);

        Map<TicketStatus, Long> countsByStatus = tickets.stream()
                .collect(Collectors.groupingBy(
                        RepairTicket::status,
                        () -> new EnumMap<>(TicketStatus.class),
                        Collectors.counting()
                ));

        Map<TicketStatus, Long> completeByStatus = new EnumMap<>(TicketStatus.class);
        Arrays.stream(TicketStatus.values())
                .forEach(status -> completeByStatus.put(status, countsByStatus.getOrDefault(status, 0L)));

        long overdueCount = tickets.stream()
                .filter(ticket -> ticket.isOverdue(now))
                .count();

        return new WorkloadReport(Collections.unmodifiableMap(completeByStatus), overdueCount);
    }
}
