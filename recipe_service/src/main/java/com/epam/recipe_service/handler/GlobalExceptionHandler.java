package com.epam.recipe_service.handler;


import com.epam.recipe_service.dto.ExceptionResponseDto;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponseDto> handleInvalidArgumentOfUserDto(MethodArgumentNotValidException e, WebRequest request){
        List<String> errorMessages = e.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .toList();

        return new ResponseEntity<>(ExceptionResponseDto.builder()
                .errorCode(HttpStatus.BAD_REQUEST)
                .errorMessage(errorMessages)
                .timestamp(LocalDateTime.now())
                .requestedURI(request.getDescription(false))
                .build(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDataIntegrityViolationException(DataIntegrityViolationException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(PasswordDoesNotMatchException.class)
    public ResponseEntity<String> handlePasswordDoesNotMatchException(PasswordDoesNotMatchException passwordDoesNotMatchException){
        return new ResponseEntity<>(passwordDoesNotMatchException.getMessage(), HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponseDto> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest request) {
        return new ResponseEntity<>(ExceptionResponseDto.builder()
                .errorMessage(Collections.singletonList(ex.getMessage()))
                .errorCode(HttpStatus.NOT_FOUND)
                .timestamp(LocalDateTime.now())
                .requestedURI(request.getDescription(false))
                .build(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RecipeClassExceptionHandle.class)
    public ResponseEntity<ExceptionResponseDto> handleRecipeClassExceptionHandle(RecipeClassExceptionHandle ex, WebRequest request) {
        return new ResponseEntity<>(ExceptionResponseDto.builder()
                .errorMessage(Collections.singletonList(ex.getMessage()))
                .errorCode(HttpStatus.NOT_FOUND)
                .timestamp(LocalDateTime.now())
                .requestedURI(request.getDescription(false))
                .build(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponseDto> handleRuntimeException(RuntimeException ex, WebRequest request) {
        return new ResponseEntity<>(ExceptionResponseDto.builder()
                .errorMessage(Collections.singletonList(ex.getMessage()))
                .errorCode(HttpStatus.INTERNAL_SERVER_ERROR)
                .timestamp(LocalDateTime.now())
                .requestedURI(request.getDescription(false))
                .build(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ExceptionResponseDto> handleBadCredentialsException(BadCredentialsException ex, WebRequest request) {
        return new ResponseEntity<>(ExceptionResponseDto.builder()
                .errorMessage(Collections.singletonList("Invalid Username or Password"))
                .errorCode(HttpStatus.UNAUTHORIZED)
                .timestamp(LocalDateTime.now())
                .requestedURI(request.getDescription(false))
                .build(), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(InvalidOtpException.class)
    public ResponseEntity<ExceptionResponseDto> handleInvalidOtpException(InvalidOtpException ex, WebRequest request) {
        return new ResponseEntity<>(ExceptionResponseDto.builder()
                .errorMessage(Collections.singletonList(ex.getMessage()))
                .errorCode(HttpStatus.UNAUTHORIZED)
                .timestamp(LocalDateTime.now())
                .requestedURI(request.getDescription(false))
                .build(), HttpStatus.UNAUTHORIZED);
    }



}
