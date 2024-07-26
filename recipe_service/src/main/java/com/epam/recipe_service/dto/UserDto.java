package com.epam.recipe_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Integer id;

    @NotBlank(message = "First Name should not be blank.")
    @Length(max = 20,message = "Length Should not exceed 20 character")
    private String firstName;

    @NotBlank(message = "Last Name should not be blank.")
    @Length(max = 20,message = "Length Should not exceed 20 character")
    private String lastName;

    @Email(message = "Email should be valid.")
    @NotBlank(message = "Email should not be blank.")
    private String email;

    @NotBlank(message = "Phone Number should not be blank.")
    @Pattern(regexp = "^\\d{10}$", message = "Phone number is not valid.")
    private String phoneNumber;

    @NotBlank(message = "Password should not be blank.")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$", message = "Password must contain one digit, one lower case letter, one upper case letter, one special character '@#$%^&+=', and be at least 8 characters long.")
    private String password;

    @NotBlank(message = "Confirm Password should not be blank.")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String confirmPassword;

    @NotBlank(message = "Roles should not be blank.")
    private String roles;

}
