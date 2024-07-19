package com.epam.recipe_service.dto;

<<<<<<< HEAD
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;
import java.util.List;

=======
import lombok.*;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class ExceptionResponseDto {
<<<<<<< HEAD

    private HttpStatus errorCode;
    private List<String> errorMessage;
    private String requestedURI;
    private LocalDateTime timestamp;
}
=======
    private HttpStatus errorCode;
    private String errorMessage;
    private String requestedURI;
    private LocalDateTime timestamp;

}



>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
