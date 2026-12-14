package com.workshop.repair.domain.model;

import com.workshop.repair.domain.exception.InvalidRequestException;
import com.workshop.repair.domain.exception.InvalidTransitionException;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

public final class RepairTicket {

    private final Long id;
    private final String deviceName;
    private final String issueDescription;
    private final TicketPriority priority;
    private final TicketStatus status;
    private final Instant receivedAt;
    private final Instant dueAt;
    private final Long technicianId;
    private final String resolution;

    private RepairTicket(
            Long id,
            String deviceName,
            String issueDescription,
            TicketPriority priority,
            TicketStatus status,
            Instant receivedAt,
            Instant dueAt,
            Long technicianId,
            String resolution
    ) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.deviceName = deviceName;
        this.issueDescription = issueDescription;
        this.priority = Objects.requireNonNull(priority, "priority must not be null");
        this.status = Objects.requireNonNull(status, "status must not be null");
        this.receivedAt = Objects.requireNonNull(receivedAt, "receivedAt must not be null");
        this.dueAt = Objects.requireNonNull(dueAt, "dueAt must not be null");
        this.technicianId = technicianId;
        this.resolution = resolution;
    }

    public static RepairTicket create(
            Long id,
            String deviceName,
            String issueDescription,
            TicketPriority priority,
            Instant receivedAt,
            Duration slaDuration
    ) {
        if (deviceName == null || deviceName.isBlank()) {
            throw new InvalidRequestException("deviceName must not be blank");
        }
        if (issueDescription == null || issueDescription.isBlank()) {
            throw new InvalidRequestException("issueDescription must not be blank");
        }
        TicketPriority resolvedPriority = priority != null ? priority : TicketPriority.NORMAL;
        Instant dueAt = calculateDueAt(receivedAt, slaDuration);
        return new RepairTicket(
                id,
                deviceName.trim(),
                issueDescription.trim(),
                resolvedPriority,
                TicketStatus.RECEIVED,
                receivedAt,
                dueAt,
                null,
                null
        );
    }

    public static RepairTicket restore(
            Long id,
            String deviceName,
            String issueDescription,
            TicketPriority priority,
            TicketStatus status,
            Instant receivedAt,
            Instant dueAt,
            Long technicianId,
            String resolution
    ) {
        return new RepairTicket(
                id,
                deviceName,
                issueDescription,
                priority,
                status,
                receivedAt,
                dueAt,
                technicianId,
                resolution
        );
    }

    public static Instant calculateDueAt(Instant receivedAt, Duration slaDuration) {
        if (receivedAt == null) {
            throw new InvalidRequestException("receivedAt must not be null");
        }
        if (slaDuration == null || slaDuration.isZero() || slaDuration.isNegative()) {
            throw new InvalidRequestException("slaDuration must be positive");
        }
        return receivedAt.plus(slaDuration);
    }

    public void ensureCanTransitionTo(TicketStatus targetStatus) {
        if (targetStatus == null) {
            throw new InvalidRequestException("Target status must not be null");
        }
        boolean allowed = switch (this.status) {
            case RECEIVED -> targetStatus == TicketStatus.IN_PROGRESS;
            case IN_PROGRESS -> targetStatus == TicketStatus.READY;
            case READY -> targetStatus == TicketStatus.ISSUED;
            case ISSUED -> false;
        };
        if (!allowed) {
            throw new InvalidTransitionException(this.status, targetStatus);
        }
    }

    public RepairTicket assignTechnician(Long technicianId) {
        if (technicianId == null) {
            throw new InvalidRequestException("technicianId is required when transitioning to IN_PROGRESS");
        }
        ensureCanTransitionTo(TicketStatus.IN_PROGRESS);
        return new RepairTicket(
                id,
                deviceName,
                issueDescription,
                priority,
                TicketStatus.IN_PROGRESS,
                receivedAt,
                dueAt,
                technicianId,
                resolution
        );
    }

    public RepairTicket completeRepair(String resolution) {
        if (resolution == null || resolution.isBlank()) {
            throw new InvalidRequestException("resolution is required when transitioning to READY");
        }
        ensureCanTransitionTo(TicketStatus.READY);
        return new RepairTicket(
                id,
                deviceName,
                issueDescription,
                priority,
                TicketStatus.READY,
                receivedAt,
                dueAt,
                technicianId,
                resolution.trim()
        );
    }

    public RepairTicket issue() {
        ensureCanTransitionTo(TicketStatus.ISSUED);
        return new RepairTicket(
                id,
                deviceName,
                issueDescription,
                priority,
                TicketStatus.ISSUED,
                receivedAt,
                dueAt,
                technicianId,
                resolution
        );
    }

    public boolean isOverdue(Instant now) {
        if (now == null) {
            throw new InvalidRequestException("Current timestamp must not be null");
        }
        return (status == TicketStatus.RECEIVED || status == TicketStatus.IN_PROGRESS)
                && now.isAfter(dueAt);
    }

    public Long id() {
        return id;
    }

    public String deviceName() {
        return deviceName;
    }

    public String issueDescription() {
        return issueDescription;
    }

    public TicketPriority priority() {
        return priority;
    }

    public TicketStatus status() {
        return status;
    }

    public Instant receivedAt() {
        return receivedAt;
    }

    public Instant dueAt() {
        return dueAt;
    }

    public Long technicianId() {
        return technicianId;
    }

    public String resolution() {
        return resolution;
    }
}
