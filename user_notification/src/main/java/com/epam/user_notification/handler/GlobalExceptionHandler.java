package com.epam.user_notification.handler;


import com.epam.user_notification.dto.ExceptionResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import java.time.LocalDateTime;
import java.util.Collections;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponseDto> handleRuntimeException(RuntimeException ex, WebRequest request) {
        return new ResponseEntity<>(ExceptionResponseDto.builder()
                .errorMessage(Collections.singletonList(ex.getMessage()))
                .errorCode(HttpStatus.INTERNAL_SERVER_ERROR)
                .timestamp(LocalDateTime.now())
                .requestedURI(request.getDescription(false))
                .build(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
