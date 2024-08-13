package com.epam.user_notification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.RequiredArgsConstructor;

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