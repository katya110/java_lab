package com.workshop.repair.application;

import com.workshop.repair.domain.exception.InvalidTransitionException;
import com.workshop.repair.domain.model.RepairTicket;
import com.workshop.repair.domain.model.Technician;
import com.workshop.repair.domain.model.TicketPriority;
import com.workshop.repair.domain.model.TicketStatus;
import com.workshop.repair.domain.repository.TechnicianRepository;
import com.workshop.repair.domain.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TicketAndWorkloadUnitTest {

    private static final Instant FIXED_NOW = Instant.parse("2026-12-13T10:00:00Z");

    private TicketRepository ticketRepository;
    private TechnicianRepository technicianRepository;
    private Clock fixedClock;
    private SlaSettings slaSettings;
    private TicketApplicationService ticketService;
    private WorkloadReportService reportService;

    @BeforeEach
    void setUp() {
        ticketRepository = new InMemoryTicketRepository();
        technicianRepository = new InMemoryTechnicianRepository();
        technicianRepository.save(new Technician(1L, "Alexey Petrov", "Laptops"));
        technicianRepository.save(new Technician(2L, "Maria Ivanova", "Audio"));
        fixedClock = Clock.fixed(FIXED_NOW, ZoneOffset.UTC);
        slaSettings = new SlaSettings(Duration.ofHours(48), Duration.ofHours(8));
        ticketService = new TicketApplicationService(ticketRepository, technicianRepository, fixedClock, slaSettings);
        reportService = new WorkloadReportService(ticketRepository, fixedClock);
    }

    @Test
    void calculatesDueAtForNormalUrgentAndDefaultPriority() {
        RepairTicket normal = ticketService.createTicket("iPad Air", "Charging port loose", TicketPriority.NORMAL);
        RepairTicket defaulted = ticketService.createTicket("Pixel 9", "Microphone mute", null);
        RepairTicket urgent = ticketService.createTicket("MacBook Pro", "No power", TicketPriority.URGENT);

        assertThat(normal.priority()).isEqualTo(TicketPriority.NORMAL);
        assertThat(normal.receivedAt()).isEqualTo(FIXED_NOW);
        assertThat(normal.dueAt()).isEqualTo(FIXED_NOW.plus(Duration.ofHours(48)));

        assertThat(defaulted.priority()).isEqualTo(TicketPriority.NORMAL);
        assertThat(defaulted.dueAt()).isEqualTo(FIXED_NOW.plus(Duration.ofHours(48)));

        assertThat(urgent.priority()).isEqualTo(TicketPriority.URGENT);
        assertThat(urgent.dueAt()).isEqualTo(FIXED_NOW.plus(Duration.ofHours(8)));
    }

    @Test
    void detectsOverdueOnlyStrictlyAfterDueAtForActiveStatuses() {
        RepairTicket urgentTicket = ticketService.createTicket("Switch", "Joy-Con drift", TicketPriority.URGENT);
        Instant exactDueAt = urgentTicket.dueAt();

        assertThat(urgentTicket.isOverdue(exactDueAt)).isFalse();
        assertThat(urgentTicket.isOverdue(exactDueAt.plusSeconds(1))).isTrue();

        WorkloadReportService atExactDeadline = new WorkloadReportService(
                ticketRepository,
                Clock.fixed(exactDueAt, ZoneOffset.UTC)
        );
        assertThat(atExactDeadline.getWorkloadReport().overdueCount()).isZero();

        WorkloadReportService afterDeadline = new WorkloadReportService(
                ticketRepository,
                Clock.fixed(exactDueAt.plusSeconds(1), ZoneOffset.UTC)
        );
        assertThat(afterDeadline.getWorkloadReport().overdueCount()).isEqualTo(1L);

        ticketService.changeStatus(urgentTicket.id(), TicketStatus.IN_PROGRESS, 1L, null);
        assertThat(afterDeadline.getWorkloadReport().overdueCount()).isEqualTo(1L);

        ticketService.changeStatus(urgentTicket.id(), TicketStatus.READY, null, "Replaced thumbstick");
        assertThat(afterDeadline.getWorkloadReport().overdueCount()).isZero();

        ticketService.changeStatus(urgentTicket.id(), TicketStatus.ISSUED, null, null);
        assertThat(afterDeadline.getWorkloadReport().overdueCount()).isZero();
    }

    @Test
    void completesFullLifecyclePreservingTechnicianAndHistory() {
        RepairTicket created = ticketService.createTicket("ThinkPad X1", "Fan rattle", TicketPriority.NORMAL);
        assertThat(created.status()).isEqualTo(TicketStatus.RECEIVED);
        assertThat(created.technicianId()).isNull();
        assertThat(created.resolution()).isNull();

        RepairTicket inProgress = ticketService.changeStatus(created.id(), TicketStatus.IN_PROGRESS, 2L, null);
        assertThat(inProgress.status()).isEqualTo(TicketStatus.IN_PROGRESS);
        assertThat(inProgress.technicianId()).isEqualTo(2L);

        RepairTicket ready = ticketService.changeStatus(created.id(), TicketStatus.READY, null, "Replaced cooling fan");
        assertThat(ready.status()).isEqualTo(TicketStatus.READY);
        assertThat(ready.technicianId()).isEqualTo(2L);
        assertThat(ready.resolution()).isEqualTo("Replaced cooling fan");

        RepairTicket issued = ticketService.changeStatus(created.id(), TicketStatus.ISSUED, null, null);
        assertThat(issued.status()).isEqualTo(TicketStatus.ISSUED);
        assertThat(issued.technicianId()).isEqualTo(2L);
        assertThat(issued.resolution()).isEqualTo("Replaced cooling fan");

        RepairTicket loaded = ticketService.getTicket(created.id());
        assertThat(loaded.status()).isEqualTo(TicketStatus.ISSUED);
        assertThat(loaded.resolution()).isEqualTo("Replaced cooling fan");
    }

    @Test
    void rejectsSkippedRepeatedAndBackwardTransitions() {
        RepairTicket ticket = ticketService.createTicket("Dell XPS", "Broken hinge", TicketPriority.NORMAL);

        assertThatThrownBy(() -> ticketService.changeStatus(ticket.id(), TicketStatus.READY, null, "Fixed"))
                .isInstanceOf(InvalidTransitionException.class);
        assertThatThrownBy(() -> ticketService.changeStatus(ticket.id(), TicketStatus.ISSUED, null, null))
                .isInstanceOf(InvalidTransitionException.class);
        assertThatThrownBy(() -> ticketService.changeStatus(ticket.id(), TicketStatus.RECEIVED, null, null))
                .isInstanceOf(InvalidTransitionException.class);

        ticketService.changeStatus(ticket.id(), TicketStatus.IN_PROGRESS, 1L, null);
        assertThatThrownBy(() -> ticketService.changeStatus(ticket.id(), TicketStatus.IN_PROGRESS, 2L, null))
                .isInstanceOf(InvalidTransitionException.class);
        assertThatThrownBy(() -> ticketService.changeStatus(ticket.id(), TicketStatus.RECEIVED, null, null))
                .isInstanceOf(InvalidTransitionException.class);
        assertThatThrownBy(() -> ticketService.changeStatus(ticket.id(), TicketStatus.ISSUED, null, null))
                .isInstanceOf(InvalidTransitionException.class);

        ticketService.changeStatus(ticket.id(), TicketStatus.READY, null, "Replaced hinge");
        assertThatThrownBy(() -> ticketService.changeStatus(ticket.id(), TicketStatus.IN_PROGRESS, 1L, null))
                .isInstanceOf(InvalidTransitionException.class);

        ticketService.changeStatus(ticket.id(), TicketStatus.ISSUED, null, null);
        assertThatThrownBy(() -> ticketService.changeStatus(ticket.id(), TicketStatus.READY, null, "Reopen"))
                .isInstanceOf(InvalidTransitionException.class);
    }

    @Test
    void filtersCombinedAndSortsByPriorityReceivedAtAndId() {
        TicketApplicationService serviceAtT1 = new TicketApplicationService(
                ticketRepository,
                technicianRepository,
                Clock.fixed(FIXED_NOW.plusSeconds(10), ZoneOffset.UTC),
                slaSettings
        );
        TicketApplicationService serviceAtT0 = ticketService;

        RepairTicket normalT0Id1 = serviceAtT0.createTicket("Device 1", "Issue 1", TicketPriority.NORMAL);
        RepairTicket urgentT1Id2 = serviceAtT1.createTicket("Device 2", "Issue 2", TicketPriority.URGENT);
        RepairTicket urgentT0Id3 = serviceAtT0.createTicket("Device 3", "Issue 3", TicketPriority.URGENT);
        RepairTicket urgentT0Id4 = serviceAtT0.createTicket("Device 4", "Issue 4", TicketPriority.URGENT);

        serviceAtT0.changeStatus(urgentT1Id2.id(), TicketStatus.IN_PROGRESS, 1L, null);

        List<RepairTicket> allSorted = ticketService.listTickets(null, null);
        assertThat(allSorted)
                .extracting(RepairTicket::id)
                .containsExactly(urgentT0Id3.id(), urgentT0Id4.id(), urgentT1Id2.id(), normalT0Id1.id());

        List<RepairTicket> receivedUrgent = ticketService.listTickets(TicketStatus.RECEIVED, TicketPriority.URGENT);
        assertThat(receivedUrgent)
                .extracting(RepairTicket::id)
                .containsExactly(urgentT0Id3.id(), urgentT0Id4.id());
    }

    @Test
    void buildsWorkloadReportIncludingZeroCountsForEmptyStatuses() {
        RepairTicket first = ticketService.createTicket("Phone", "Screen", TicketPriority.URGENT);
        RepairTicket second = ticketService.createTicket("Tablet", "Battery", TicketPriority.NORMAL);
        ticketService.changeStatus(second.id(), TicketStatus.IN_PROGRESS, 1L, null);

        WorkloadReport report = reportService.getWorkloadReport();

        assertThat(report.byStatus())
                .containsEntry(TicketStatus.RECEIVED, 1L)
                .containsEntry(TicketStatus.IN_PROGRESS, 1L)
                .containsEntry(TicketStatus.READY, 0L)
                .containsEntry(TicketStatus.ISSUED, 0L);
        assertThat(report.overdueCount()).isZero();
        assertThat(first.status()).isEqualTo(TicketStatus.RECEIVED);
    }
}
