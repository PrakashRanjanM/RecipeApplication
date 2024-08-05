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
public class PasswordResetRequestDto {

    @Email(message = UserConstants.EMAIL_VALID)
    @NotBlank(message = UserConstants.EMAIL_BLANK)
    private String email;

    @NotBlank(message = UserConstants.PASSWORD_BLANK)
    @Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$", message = UserConstants.PASSWORD_COMPLEXITY)
    private String newPassword;

    @NotBlank(message = UserConstants.CONFIRM_PASSWORD_BLANK)
    private String confirmPassword;
}