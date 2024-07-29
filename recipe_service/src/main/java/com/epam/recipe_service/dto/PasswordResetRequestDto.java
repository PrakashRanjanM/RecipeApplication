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
public class PasswordResetRequestDto {

    @Email(message = "Email should be valid.")
    @NotBlank(message = "Email should not be blank.")
    private String email;

    @NotBlank(message = "Password should not be blank.")
    @Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$", message = "Password must contain one digit, one lower case letter, one upper case letter, one special character '@#$%^&+=', and be at least 8 characters long.")
    private String newPassword;

    @NotBlank(message = "Confirm password should not be blank.")
    private String confirmPassword;
}
