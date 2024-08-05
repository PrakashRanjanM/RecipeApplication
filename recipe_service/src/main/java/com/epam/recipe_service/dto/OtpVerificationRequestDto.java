package com.epam.recipe_service.dto;

import com.epam.recipe_service.constants.UserConstants;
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

    @Email(message = UserConstants.EMAIL_VALID)
    @NotBlank(message = UserConstants.EMAIL_BLANK)
    private String email;

    @NotBlank(message = UserConstants.OTP_BLANK)
    @Pattern(regexp = "^\\d{6}$", message = UserConstants.OTP_PATTERN)
    private Integer otp;
}