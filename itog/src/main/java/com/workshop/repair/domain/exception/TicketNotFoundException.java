package com.workshop.repair.domain.exception;

public class TicketNotFoundException extends DomainException {

    public TicketNotFoundException(Long id) {
        super(ErrorCode.TICKET_NOT_FOUND, "Repair ticket not found: " + id);
    }
}
