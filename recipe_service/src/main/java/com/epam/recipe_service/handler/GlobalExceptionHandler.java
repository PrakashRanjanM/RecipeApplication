package com.epam.recipe_service.handler;


import com.epam.recipe_service.dto.ExceptionResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponseDto> handleInvalidArgumentOfUserDto(Exception e, WebRequest request){
        return new ResponseEntity<>(ExceptionResponseDto.builder()
                .errorCode(HttpStatus.BAD_REQUEST)
                .errorMessage(e.getLocalizedMessage())
                .timestamp(LocalDateTime.now())
                .requestedURI(request.getDescription(false))
                .build(), HttpStatus.BAD_REQUEST);
    }
}
