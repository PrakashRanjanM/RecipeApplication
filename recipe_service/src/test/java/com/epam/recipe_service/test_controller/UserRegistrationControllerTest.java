package com.epam.recipe_service.test_controller;

import com.epam.recipe_service.controller.UserRegistrationController;
import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.service.UserRegistrationServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@WebMvcTest(UserRegistrationController.class)
class UserRegistrationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserRegistrationServiceImpl userRegistrationService;

    @Autowired
    private ObjectMapper objectMapper;

    private UserDto userDto;

    @BeforeEach
    void setUp() {
        userDto = new UserDto(null, "John", "Doe", "johny@example.com", "1234557890", "Passwoord@123", "Passwoord@123");
    }

    @Test
    void shouldReturnUserDto_whenProvidedValidData() throws Exception {
        when(userRegistrationService.registerUser(any(UserDto.class)))
                .thenReturn(new ResponseEntity<>(userDto, HttpStatus.CREATED));

        String json = "{\"id\":null,\"firstName\":\"John\",\"lastName\":\"Doe\",\"email\":\"johny@example.com\",\"phoneNumber\":\"1234557890\",\"password\":\"Passwoord@123\",\"confirmPassword\":\"Passwoord@123\"}";
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.email").value(userDto.getEmail()));
    }

    @Test
    void shouldReturnHttpStatusUnprocessableEntity_whenPasswordConfirmationDoesNotMatch() throws Exception {
        when(userRegistrationService.registerUser(any(UserDto.class))).thenThrow(new PasswordDoesNotMatchException("Your Password and Confirm Password does not matched."));

        String json = "{\"id\":null,\"firstName\":\"John\",\"lastName\":\"Doe\",\"email\":\"johny@example.com\",\"phoneNumber\":\"1234557890\",\"password\":\"Passwoord@123\",\"confirmPassword\":\"Passwoord@223\"}";

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isUnprocessableEntity());
    }
}