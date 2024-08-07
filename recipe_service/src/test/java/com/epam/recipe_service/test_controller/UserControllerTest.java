package com.epam.recipe_service.test_controller;

import com.epam.recipe_service.config.SecurityConfig;
import com.epam.recipe_service.controller.UserController;
import com.epam.recipe_service.dto.LoginDto;
import com.epam.recipe_service.dto.TokenResponseDto;
import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.repository.ResetPasswordTokenRepository;
import com.epam.recipe_service.service.CustomUserDetailsService;
import com.epam.recipe_service.service.EmailNotification;
import com.epam.recipe_service.service.UserServiceImpl;
import com.epam.recipe_service.utils.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.doNothing;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@WebMvcTest(value = UserController.class,
        includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
                classes = SecurityConfig.class))

@Import(SecurityConfig.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserServiceImpl userRegistrationService;

    @MockBean
    private ResetPasswordTokenRepository resetPasswordTokenRepository;

    @MockBean
    private EmailNotification emailNotification;

    @MockBean
    private JwtUtil jwtUtil;


    @Autowired
    private ObjectMapper objectMapper;

    private UserDto userDto;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @BeforeEach
    void setUp() {
        userDto = new UserDto(null, "John",
                "Doe", "johny@example.com",
                "1234557890", "Passwoord@123",
                "Passwoord@123","USER");
    }

    @Test
    @WithMockUser
    void shouldReturnUserDto_whenProvidedValidData() throws Exception {

        when(userRegistrationService.registerUser(any(UserDto.class)))
                .thenReturn(userDto);

        String json = "{\"id\":null,\"firstName\":\"John\",\"lastName\"" +
                ":\"Doe\",\"email\":\"johny@example.com\",\"phoneNumber\"" +
                ":\"1234557890\",\"password\":\"Passwoord@123\"," +
                "\"confirmPassword\":\"Passwoord@123\",\"roles\":\"USER\"}";
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.email").value(userDto.getEmail()));
    }

    @Test
    @WithMockUser
    void shouldReturnHttpStatusUnprocessableEntity_whenPasswordConfirmationDoesNotMatch() throws Exception {
        when(userRegistrationService.registerUser(any(UserDto.class))).thenThrow(new PasswordDoesNotMatchException("Your Password and Confirm Password does not matched."));

        String json = "{\"id\":null,\"firstName\":\"John\",\"lastName\":\"Doe\",\"email\":\"johny@example.com\",\"phoneNumber\":\"1234557890\",\"password\":\"Passwoord@123\",\"confirmPassword\":\"Passwoord@223\",\"roles\":\"USER\"}";

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void shouldReturnSuccessMessage_whenLoginIsSuccessful() throws Exception {

        LoginDto loginDto = new LoginDto("srv@eamil.com","password");
        TokenResponseDto tokenResponseDto = new TokenResponseDto("token","Bearer");


        when(userRegistrationService.loginUser(any())).thenReturn(tokenResponseDto);
        mockMvc.perform(MockMvcRequestBuilders
                .post("/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginDto))
        ).andExpect(MockMvcResultMatchers.status().isOk());

        Mockito.verify(userRegistrationService, Mockito.times(1)).loginUser(any());
    }

    @Test
    @WithMockUser
    void shouldCreateOtp_whenEmailExists() throws Exception {
        when(userRegistrationService.createOtp(anyString())).thenReturn(123456);

        mockMvc.perform(post("/users/otp")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("\"john@example.com\""))
                .andExpect(status().isOk())
                .andExpect(content().string("OTP created and sent successfully to your mail account"));
    }
    @Test
    @WithMockUser
    void shouldResendOtp_whenEmailExists() throws Exception {
        when(userRegistrationService.createOtp(anyString())).thenReturn(123456);

        mockMvc.perform(post("/users/otp/resend")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("\"john@example.com\""))
                .andExpect(status().isOk())
                .andExpect(content().string("OTP resent successfully to your mail account"));
    }

    @Test
    @WithMockUser
    void shouldVerifyOtp_whenOtpIsValid() throws Exception {
        doNothing().when(userRegistrationService).verifyOtp(anyString(), anyInt());

        mockMvc.perform(post("/users/otp/verification")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"john@example.com\",\"otp\":\"123456\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("OTP verified"));
    }

    @Test
    @WithMockUser
    void shouldResetPassword_whenEmailExistsAndPasswordsMatch() throws Exception {
        doNothing().when(userRegistrationService).resetPassword(anyString(), anyString());

        mockMvc.perform(post("/users/password")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"john@example.com\",\"newPassword\":\"Password@123\",\"confirmPassword\":\"Password@123\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Password reset successfully"));
    }

    @Test
    @WithMockUser
    void shouldReturnBadRequest_whenEmailExistsAndPasswordsDoNotMatch() throws Exception {
        mockMvc.perform(post("/users/password")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"john@example.com\",\"newPassword\":\"Password@123\",\"confirmPassword\":\"Password@124\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("New password and confirm password do not match"));
    }
}