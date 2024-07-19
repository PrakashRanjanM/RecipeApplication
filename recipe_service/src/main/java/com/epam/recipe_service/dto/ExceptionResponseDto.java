package com.epam.recipe_service.dto;


import lombok.*;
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
