package com.workshop.repair.domain.exception;

public class TechnicianNotFoundException extends DomainException {

    public TechnicianNotFoundException(Long id) {
        super(ErrorCode.TECHNICIAN_NOT_FOUND, "Technician not found: " + id);
    }
}
