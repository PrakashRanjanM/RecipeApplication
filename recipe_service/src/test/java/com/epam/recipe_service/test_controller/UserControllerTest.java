package com.epam.recipe_service.test_controller;

import com.epam.recipe_service.config.SecurityConfig;
import com.epam.recipe_service.controller.UserController;
import com.epam.recipe_service.dto.LoginDto;
import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.service.CustomUserDetailsService;
import com.epam.recipe_service.service.UserServiceImpl;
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
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@WebMvcTest(value = UserController.class,
        includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
                classes = SecurityConfig.class))
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserServiceImpl userRegistrationService;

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

        when(userRegistrationService.loginUser(any())).thenReturn(anyString());
        mockMvc.perform(MockMvcRequestBuilders
                .post("/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginDto))
        ).andExpect(MockMvcResultMatchers.status().isOk());

        Mockito.verify(userRegistrationService, Mockito.times(1)).loginUser(any());
    }
}