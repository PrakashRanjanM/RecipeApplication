package com.epam.recipe_service.handler;

<<<<<<< HEAD
<<<<<<< HEAD
import com.epam.recipe_service.dto.ExceptionResponseDto;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
=======


=======
import com.epam.recipe_service.dto.ExceptionResponseDto;
>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponseDto> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest request) {
        return new ResponseEntity<>(ExceptionResponseDto.builder().errorMessage(ex.getMessage()).errorCode(HttpStatus.NOT_FOUND).timestamp(LocalDateTime.now())

                .requestedURI(request.getDescription(false)).build(), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponseDto> handleGeneralException(Exception ex,WebRequest request) {
        return new ResponseEntity<>(ExceptionResponseDto.builder().errorMessage(ex.getMessage()).errorCode(HttpStatus.INTERNAL_SERVER_ERROR).timestamp(LocalDateTime.now())

                .requestedURI(request.getDescription(false)).build(), HttpStatus.INTERNAL_SERVER_ERROR);

    }

}


<<<<<<< HEAD
>>>>>>> 2b0f9e8 (changed naming convention of test cases appropriately and created service and repository methods for GET API)
=======



>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
