package com.epam.recipe_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
public class OtpVerificationRequestDto {

    @Email(message = "Email should be valid.")
    @NotBlank(message = "Email should not be blank.")
    private String email;

    @NotBlank(message = "OTP should not be blank.")
    @Pattern(regexp = "^\\d{6}$", message = "OTP must be a 6-digit number.")
    private Integer otp;
}
