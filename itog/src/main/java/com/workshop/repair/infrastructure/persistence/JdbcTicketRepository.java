package com.workshop.repair.infrastructure.persistence;

import com.workshop.repair.domain.exception.InvalidTransitionException;
import com.workshop.repair.domain.exception.TicketNotFoundException;
import com.workshop.repair.domain.model.RepairTicket;
import com.workshop.repair.domain.model.TicketPriority;
import com.workshop.repair.domain.model.TicketStatus;
import com.workshop.repair.domain.repository.TicketRepository;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.sql.Types;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;

@Repository
public class JdbcTicketRepository implements TicketRepository {

    private static final String SELECT_TICKET_COLUMNS = """
            SELECT id, device_name, issue_description, priority, status, received_at, due_at, technician_id, resolution
            FROM repair_tickets
            """;

    private static final RowMapper<RepairTicket> TICKET_ROW_MAPPER = (rs, rowNum) -> {
        Long technicianId = rs.getObject("technician_id", Long.class);
        Instant receivedAt = rs.getObject("received_at", OffsetDateTime.class).toInstant();
        Instant dueAt = rs.getObject("due_at", OffsetDateTime.class).toInstant();
        return RepairTicket.restore(
                rs.getLong("id"),
                rs.getString("device_name"),
                rs.getString("issue_description"),
                TicketPriority.valueOf(rs.getString("priority")),
                TicketStatus.valueOf(rs.getString("status")),
                receivedAt,
                dueAt,
                technicianId,
                rs.getString("resolution")
        );
    };

    private final JdbcClient jdbcClient;
    private final TransactionTemplate transactionTemplate;

    public JdbcTicketRepository(JdbcClient jdbcClient, PlatformTransactionManager transactionManager) {
        this.jdbcClient = jdbcClient;
        this.transactionTemplate = new TransactionTemplate(transactionManager);
    }

    @Override
    public Long nextId() {
        return jdbcClient.sql("SELECT nextval('repair_ticket_seq')")
                .query(Long.class)
                .single();
    }

    @Override
    public RepairTicket save(RepairTicket ticket) {
        jdbcClient.sql("""
                        INSERT INTO repair_tickets (
                            id, device_name, issue_description, priority, status, received_at, due_at, technician_id, resolution
                        ) VALUES (
                            :id, :deviceName, :issueDescription, :priority, :status, :receivedAt, :dueAt, :technicianId, :resolution
                        )
                        """)
                .param("id", ticket.id())
                .param("deviceName", ticket.deviceName())
                .param("issueDescription", ticket.issueDescription())
                .param("priority", ticket.priority().name())
                .param("status", ticket.status().name())
                .param("receivedAt", OffsetDateTime.ofInstant(ticket.receivedAt(), ZoneOffset.UTC))
                .param("dueAt", OffsetDateTime.ofInstant(ticket.dueAt(), ZoneOffset.UTC))
                .param("technicianId", ticket.technicianId(), Types.BIGINT)
                .param("resolution", ticket.resolution(), Types.VARCHAR)
                .update();
        return ticket;
    }

    @Override
    public Optional<RepairTicket> findById(Long id) {
        return jdbcClient.sql(SELECT_TICKET_COLUMNS + " WHERE id = :id")
                .param("id", id)
                .query(TICKET_ROW_MAPPER)
                .optional();
    }

    @Override
    public List<RepairTicket> findAll() {
        return jdbcClient.sql(SELECT_TICKET_COLUMNS)
                .query(TICKET_ROW_MAPPER)
                .list();
    }

    @Override
    public RepairTicket updateAtomically(Long id, UnaryOperator<RepairTicket> updater) {
        return transactionTemplate.execute(txStatus -> {
            RepairTicket existing = jdbcClient.sql(SELECT_TICKET_COLUMNS + " WHERE id = :id FOR UPDATE")
                    .param("id", id)
                    .query(TICKET_ROW_MAPPER)
                    .optional()
                    .orElseThrow(() -> new TicketNotFoundException(id));

            RepairTicket updated = updater.apply(existing);

            int rowsAffected = jdbcClient.sql("""
                            UPDATE repair_tickets
                            SET status = :newStatus,
                                technician_id = :technicianId,
                                resolution = :resolution
                            WHERE id = :id AND status = :expectedStatus
                            """)
                    .param("newStatus", updated.status().name())
                    .param("technicianId", updated.technicianId(), Types.BIGINT)
                    .param("resolution", updated.resolution(), Types.VARCHAR)
                    .param("id", id)
                    .param("expectedStatus", existing.status().name())
                    .update();

            if (rowsAffected != 1) {
                throw new InvalidTransitionException(existing.status(), updated.status());
            }
            return updated;
        });
    }
}
