package com.daniel.graduation_project.exception;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.daniel.graduation_project.exception.exceptions.DuplicateResourceException;
import com.daniel.graduation_project.exception.exceptions.InvalidTokenException;
import com.daniel.graduation_project.model.exception_models.ErrorResponseDto;

import jakarta.persistence.EntityNotFoundException;

@ControllerAdvice 
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGenericException(
        Exception e
    ) {
        log.error("Handle exception ", e);

        var errorMessage = new ErrorResponseDto(
            "Internal server error",
            e.getMessage(),
            LocalDateTime.now()
        );

        return ResponseEntity
            .status(500)
            .body(errorMessage);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleEntityNotFoundException(
        Exception e
    ) {
        log.error("Handle EntityNotFoundException", e);

        var errorMessage = new ErrorResponseDto(
            "Not found Entity",
            e.getMessage(),
            LocalDateTime.now()
        );

        return ResponseEntity
            .status(500)
            .body(errorMessage);
    }

    @ExceptionHandler(exception = {
        IllegalArgumentException.class, 
        IllegalStateException.class,
        MethodArgumentNotValidException.class
    })
    public ResponseEntity<ErrorResponseDto> handleIllegalArgumentException(
        Exception e
    ) {
        log.error("Handle IllegalArgumentException", e);

        var errorMessage = new ErrorResponseDto(
            "Bad request",
            e.getMessage(),
            LocalDateTime.now()
        );

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(errorMessage);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponseDto> handleDuplicateResourceException(
        Exception e
    ) {
        log.error("Handle DuplicateResourceException");

        var errorMessage = new ErrorResponseDto(
            "This email is already in use",
            e.getMessage(),
            LocalDateTime.now()
        );

        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(errorMessage);
    }

    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<ErrorResponseDto> handleInvalidTokenException(
        Exception e
    ) {
        log.error("Handle DuplicateResourceException");

        var errorMessage = new ErrorResponseDto(
            "error verification.",
            e.getMessage(),
            LocalDateTime.now()
        );

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(errorMessage);
    }
}
