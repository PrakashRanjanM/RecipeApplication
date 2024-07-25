package com.epam.recipe_service.test_service;

import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.entity.UserEntity;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.repository.UserRepository;
import com.epam.recipe_service.service.UserRegistrationServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class UserRegistrationServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private UserRegistrationServiceImpl userRegistrationService;

    @Captor
    private ArgumentCaptor<UserEntity> userEntityCaptor;

    private UserDto userDto;
    private UserEntity userEntity;

    @BeforeEach
    void setUp() {
        userDto = new UserDto(null, "John", "Doe", "john.doe@example.com", "1234567890", "Password@123", "Password@123");
        userEntity = new UserEntity(1, "John", "Doe", "john.doe@example.com", "1234567890", "Password@123");

         // Mock the ObjectMapper to simulate conversion between UserDto and UserEntity
        lenient().when(objectMapper.convertValue(any(UserDto.class), eq(UserEntity.class))).thenReturn(userEntity);
        lenient().when(objectMapper.convertValue(any(UserEntity.class), eq(UserDto.class))).thenReturn(userDto);
    }

    @Test
    void shouldRegisterUser_whenValidUserDtoProvided() throws PasswordDoesNotMatchException {
        when(userRepository.save(any(UserEntity.class))).thenReturn(userEntity);

        ResponseEntity<UserDto> response = userRegistrationService.registerUser(userDto);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isEqualTo(userDto);

        verify(userRepository).save(userEntityCaptor.capture());
        assertThat(userEntityCaptor.getValue().getEmail()).isEqualTo(userDto.getEmail());
    }

    @Test
    void shouldThrowPasswordDoesNotMatchException_whenPasswordsDoNotMatch() {
        userDto.setConfirmPassword("WrongPassword");

        assertThrows(PasswordDoesNotMatchException.class, () -> userRegistrationService.registerUser(userDto));
    }

    @Test
    void shouldFailToRegisterUser_whenEmailAlreadyExists() {
        when(userRepository.save(any(UserEntity.class))).thenThrow(new RuntimeException("DataIntegrityViolationException: email already exists"));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> userRegistrationService.registerUser(userDto));

        assertThat(exception.getMessage()).contains("email already exists");
    }

    @Test
    void shouldFailToRegisterUser_whenPhoneNumberAlreadyExists() {
        when(userRepository.save(any(UserEntity.class))).thenThrow(new RuntimeException("DataIntegrityViolationException: phone number already exists"));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> userRegistrationService.registerUser(userDto));

        assertThat(exception.getMessage()).contains("phone number already exists");
    }
}