package com.workshop.repair.web;

import com.workshop.repair.domain.exception.ErrorCode;
import com.workshop.repair.domain.exception.InvalidRequestException;
import com.workshop.repair.domain.exception.InvalidTransitionException;
import com.workshop.repair.domain.exception.TechnicianNotFoundException;
import com.workshop.repair.domain.exception.TicketNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ProblemDetail> handleInvalidRequest(InvalidRequestException ex) {
        return problemResponse(HttpStatus.BAD_REQUEST, ErrorCode.INVALID_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleValidation(MethodArgumentNotValidException ex) {
        String detail = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.joining("; "));
        if (detail.isBlank()) {
            detail = "Invalid request payload";
        }
        return problemResponse(HttpStatus.BAD_REQUEST, ErrorCode.INVALID_REQUEST, detail);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> handleUnreadableBody(HttpMessageNotReadableException ex) {
        return problemResponse(HttpStatus.BAD_REQUEST, ErrorCode.INVALID_REQUEST, "Malformed JSON or invalid field value");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ProblemDetail> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String detail = "Invalid parameter '" + ex.getName() + "'";
        return problemResponse(HttpStatus.BAD_REQUEST, ErrorCode.INVALID_REQUEST, detail);
    }

    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleTicketNotFound(TicketNotFoundException ex) {
        return problemResponse(HttpStatus.NOT_FOUND, ErrorCode.TICKET_NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(TechnicianNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleTechnicianNotFound(TechnicianNotFoundException ex) {
        return problemResponse(HttpStatus.NOT_FOUND, ErrorCode.TECHNICIAN_NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(InvalidTransitionException.class)
    public ResponseEntity<ProblemDetail> handleInvalidTransition(InvalidTransitionException ex) {
        return problemResponse(HttpStatus.CONFLICT, ErrorCode.INVALID_TRANSITION, ex.getMessage());
    }

    private ResponseEntity<ProblemDetail> problemResponse(HttpStatus status, ErrorCode code, String detail) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(status, detail);
        problemDetail.setTitle(status.getReasonPhrase());
        problemDetail.setProperty("code", code.name());
        return ResponseEntity.status(status)
                .contentType(MediaType.APPLICATION_PROBLEM_JSON)
                .body(problemDetail);
    }
}
