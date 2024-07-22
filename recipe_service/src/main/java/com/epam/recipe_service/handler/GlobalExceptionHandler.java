package com.epam.recipe_service.handler;

import com.epam.recipe_service.dto.ExceptionResponseDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponseDto> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest request) {
        logger.error("ResourceNotFoundException caught: {}", ex.getMessage());
        return new ResponseEntity<>(ExceptionResponseDto.builder()
                .errorMessage(ex.getMessage())
                .errorCode(HttpStatus.NOT_FOUND)
                .timestamp(LocalDateTime.now())
                .requestedURI(request.getDescription(false))
                .build(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponseDto> handleGlobalException(Exception ex, WebRequest request) {
        logger.error("Exception caught: {}", ex.getMessage());
        return new ResponseEntity<>(ExceptionResponseDto.builder()
                .errorMessage(ex.getMessage())
                .errorCode(HttpStatus.INTERNAL_SERVER_ERROR)
                .timestamp(LocalDateTime.now())
                .requestedURI(request.getDescription(false))
                .build(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
