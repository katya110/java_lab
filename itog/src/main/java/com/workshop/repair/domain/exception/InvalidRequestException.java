package com.workshop.repair.domain.exception;

public class InvalidRequestException extends DomainException {

    public InvalidRequestException(String message) {
        super(ErrorCode.INVALID_REQUEST, message);
    }
}
