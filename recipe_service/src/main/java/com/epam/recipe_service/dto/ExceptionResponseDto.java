package com.epam.recipe_service.dto;

import lombok.AllArgsConstructor;
<<<<<<< HEAD
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.RequiredArgsConstructor;
=======
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.Builder;
>>>>>>> 4e05a88 (did some refactoring)
import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class ExceptionResponseDto {

    private HttpStatus errorCode;
    private List<String> errorMessage;
    private String requestedURI;
    private LocalDateTime timestamp;
}