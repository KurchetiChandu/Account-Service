package com.murthyit.accountservice.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleAccountNotFound(AccountNotFoundException ex, HttpServletRequest request) {
        return buildResponse( HttpStatus.NOT_FOUND,
                "ACCOUNT_NOT_FOUND",
                                                 ex.getMessage(),
                                                 request.getRequestURI() );
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientBalance( InsufficientBalanceException ex, HttpServletRequest request) {
        return buildResponse( HttpStatus.BAD_REQUEST,
                    "INSUFFICIENT_BALANCE",
                                                       ex.getMessage(),
                                                       request.getRequestURI() );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument( IllegalArgumentException ex, HttpServletRequest request) {
        return buildResponse( HttpStatus.BAD_REQUEST,
                      "BAD_REQUEST",
                                                          ex.getMessage(),
                request.getRequestURI() );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException( Exception ex, HttpServletRequest request) {
        return buildResponse( HttpStatus.INTERNAL_SERVER_ERROR,
                    "INTERNAL_SERVER_ERROR",
                ex.getMessage(),
                                                   request.getRequestURI() );
    }

    private ResponseEntity<ErrorResponse> buildResponse( HttpStatus status, String error, String message, String path) {
        ErrorResponse response = ErrorResponse.builder()
                                                                                             .timestamp(LocalDateTime.now())
                                                                                              .status(status.value())
                                                                                             .error(error)
                                                                                              .message(message)
                                                                                              .path(path)
                                                                                              .build();
        return ResponseEntity .status(status) .body(response);
    }

}
