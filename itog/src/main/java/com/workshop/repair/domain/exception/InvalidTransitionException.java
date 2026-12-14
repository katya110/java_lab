package com.workshop.repair.domain.exception;

import com.workshop.repair.domain.model.TicketStatus;

public class InvalidTransitionException extends DomainException {

    public InvalidTransitionException(TicketStatus currentStatus, TicketStatus targetStatus) {
        super(
                ErrorCode.INVALID_TRANSITION,
                "Cannot transition repair ticket from " + currentStatus + " to " + targetStatus
        );
    }
}
