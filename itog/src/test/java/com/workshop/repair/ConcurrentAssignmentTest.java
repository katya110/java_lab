package com.workshop.repair;

import com.workshop.repair.application.TicketApplicationService;
import com.workshop.repair.domain.exception.ErrorCode;
import com.workshop.repair.domain.exception.InvalidTransitionException;
import com.workshop.repair.domain.model.RepairTicket;
import com.workshop.repair.domain.model.TicketPriority;
import com.workshop.repair.domain.model.TicketStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ConcurrentAssignmentTest {

    @DynamicPropertySource
    static void registerPostgresProperties(DynamicPropertyRegistry registry) {
        PostgresTestSupport.registerIsolatedDatabase(registry);
    }

    @Autowired
    private TicketApplicationService service;

    @Test
    void allowsExactlyOneTechnicianAssignmentInPostgresWhenTwoThreadsRace() throws Exception {
        RepairTicket ticket = service.createTicket("Steam Deck", "Trigger stuck", TicketPriority.URGENT);

        CountDownLatch readyLatch = new CountDownLatch(2);
        CountDownLatch startLatch = new CountDownLatch(1);

        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
            Callable<AttemptResult> taskOne = () -> runAssignment(ticket.id(), 1L, readyLatch, startLatch);
            Callable<AttemptResult> taskTwo = () -> runAssignment(ticket.id(), 2L, readyLatch, startLatch);

            Future<AttemptResult> futureOne = executor.submit(taskOne);
            Future<AttemptResult> futureTwo = executor.submit(taskTwo);

            assertThat(readyLatch.await(5, TimeUnit.SECONDS)).isTrue();
            startLatch.countDown();

            AttemptResult resultOne = futureOne.get(10, TimeUnit.SECONDS);
            AttemptResult resultTwo = futureTwo.get(10, TimeUnit.SECONDS);

            List<AttemptResult> results = List.of(resultOne, resultTwo);
            List<AttemptResult> successes = results.stream().filter(AttemptResult::success).toList();
            List<AttemptResult> conflicts = results.stream().filter(r -> !r.success()).toList();

            assertThat(successes).hasSize(1);
            assertThat(conflicts).hasSize(1);
            assertThat(conflicts.getFirst().errorCode()).isEqualTo(ErrorCode.INVALID_TRANSITION);

            RepairTicket persisted = service.getTicket(ticket.id());
            assertThat(persisted.status()).isEqualTo(TicketStatus.IN_PROGRESS);
            assertThat(persisted.technicianId()).isEqualTo(successes.getFirst().technicianId());
        }
    }

    private AttemptResult runAssignment(
            Long ticketId,
            Long technicianId,
            CountDownLatch readyLatch,
            CountDownLatch startLatch
    ) throws InterruptedException {
        readyLatch.countDown();
        if (!startLatch.await(5, TimeUnit.SECONDS)) {
            throw new IllegalStateException("Timed out waiting for concurrent start");
        }
        try {
            service.changeStatus(ticketId, TicketStatus.IN_PROGRESS, technicianId, null);
            return new AttemptResult(true, technicianId, null);
        } catch (InvalidTransitionException ex) {
            return new AttemptResult(false, technicianId, ex.getErrorCode());
        }
    }

    private record AttemptResult(boolean success, Long technicianId, ErrorCode errorCode) {
    }
}
