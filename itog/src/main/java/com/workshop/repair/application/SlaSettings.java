package com.workshop.repair.application;

import java.time.Duration;

public record SlaSettings(Duration normal, Duration urgent) {

    public SlaSettings {
        if (normal == null || urgent == null) {
            throw new IllegalArgumentException("SLA durations must not be null");
        }
        if (normal.isZero() || normal.isNegative() || urgent.isZero() || urgent.isNegative()) {
            throw new IllegalArgumentException("SLA durations must be strictly positive");
        }
        if (urgent.compareTo(normal) >= 0) {
            throw new IllegalArgumentException("Urgent SLA duration must be strictly less than normal SLA duration");
        }
    }

    public Duration forPriority(com.workshop.repair.domain.model.TicketPriority priority) {
        return priority == com.workshop.repair.domain.model.TicketPriority.URGENT ? urgent : normal;
    }
}
