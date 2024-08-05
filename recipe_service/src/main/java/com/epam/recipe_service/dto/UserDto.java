package com.epam.recipe_service.dto;

import com.epam.recipe_service.constants.UserConstants;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonProperty;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Integer id;

    @NotBlank(message = UserConstants.FIRST_NAME_BLANK)
    @Size(max = 20, message = UserConstants.NAME_LENGTH)
    private String firstName;

    @NotBlank(message = UserConstants.LAST_NAME_BLANK)
    @Size(max = 20, message = UserConstants.NAME_LENGTH)
    private String lastName;

    @Email(message = UserConstants.EMAIL_VALID)
    @NotBlank(message = UserConstants.EMAIL_BLANK)
    private String email;

    @NotBlank(message = UserConstants.PHONE_BLANK)
    @Pattern(regexp = "^\\d{10}$", message = UserConstants.PHONE_INVALID)
    private String phoneNumber;

    @NotBlank(message = UserConstants.PASSWORD_BLANK)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$", message = UserConstants.PASSWORD_COMPLEXITY)
    private String password;

    @NotBlank(message = UserConstants.CONFIRM_PASSWORD_BLANK)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String confirmPassword;

    @NotBlank(message = UserConstants.ROLES_BLANK)
    private String roles;
}