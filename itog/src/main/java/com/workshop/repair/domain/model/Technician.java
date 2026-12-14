package com.workshop.repair.domain.model;

import com.workshop.repair.domain.exception.InvalidRequestException;

public record Technician(Long id, String name, String specialization) {

    public Technician {
        if (id == null) {
            throw new InvalidRequestException("Technician id is required");
        }
        if (name == null || name.isBlank()) {
            throw new InvalidRequestException("Technician name is required");
        }
        if (specialization == null || specialization.isBlank()) {
            throw new InvalidRequestException("Technician specialization is required");
        }
        name = name.trim();
        specialization = specialization.trim();
    }
}
