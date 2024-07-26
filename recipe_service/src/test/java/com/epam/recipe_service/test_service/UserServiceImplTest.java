package com.epam.recipe_service.test_service;

import com.epam.recipe_service.dto.LoginDto;
import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.entity.UserEntity;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.repository.UserRepository;
import com.epam.recipe_service.service.EmailNotification;
import com.epam.recipe_service.service.EmailService;
import com.epam.recipe_service.service.UserServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private EmailService emailService;

    @Mock
    private EmailNotification emailNotification;

    @InjectMocks
    private UserServiceImpl userService;

    @Captor
    private ArgumentCaptor<UserEntity> userEntityCaptor;

    private UserDto userDto;
    private UserEntity userEntity;

    @BeforeEach
    void setUp() {
        userDto = new UserDto(null, "John", "Doe", "john@example.com", "1234567890", "Password@123", "Password@123", "USER");
        userEntity = new UserEntity(1, "John", "Doe", "john@example.com", "1234567890", "encodedPassword", "USER");
    }

    @Test
    void shouldRegisterUser_whenValidUserDtoProvided() throws PasswordDoesNotMatchException {
        when(objectMapper.convertValue(any(UserDto.class), eq(UserEntity.class))).thenReturn(userEntity);
        when(objectMapper.convertValue(any(UserEntity.class), eq(UserDto.class))).thenReturn(userDto);
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");

        when(userRepository.save(any(UserEntity.class))).thenReturn(userEntity);

        UserDto result = userService.registerUser(userDto);

        assertThat(result.getEmail()).isEqualTo(userDto.getEmail());
        verify(userRepository).save(any(UserEntity.class));
    }

    @Test
    void shouldThrowPasswordDoesNotMatchException_whenPasswordsDoNotMatch() {
        userDto.setConfirmPassword("Password@124");

        assertThrows(PasswordDoesNotMatchException.class, () -> userService.registerUser(userDto));

        verifyNoInteractions(userRepository);
    }
    

    @Test
    void shouldSaveUserWithEncodedPassword_whenUserDtoIsProvided() throws PasswordDoesNotMatchException {
        when(objectMapper.convertValue(any(UserDto.class), eq(UserEntity.class))).thenReturn(userEntity);
        when(userRepository.save(any(UserEntity.class))).thenReturn(userEntity);
        when(passwordEncoder.encode(userDto.getPassword())).thenReturn("encodedPassword");
        when(objectMapper.convertValue(any(UserEntity.class),eq(UserDto.class))).thenReturn(userDto);

        userService.registerUser(userDto);

        verify(passwordEncoder).encode(userDto.getPassword());
        verify(userRepository).save(userEntityCaptor.capture());
        assertThat(userEntityCaptor.getValue().getPassword()).isEqualTo("encodedPassword");
    }
    @Test
    void shouldReturnCorrectUserDtoAfterSaving() throws PasswordDoesNotMatchException {
        when(objectMapper.convertValue(any(UserDto.class), eq(UserEntity.class))).thenReturn(userEntity);
        when(userRepository.save(any(UserEntity.class))).thenReturn(userEntity);
        when(objectMapper.convertValue(any(UserEntity.class), eq(UserDto.class))).thenReturn(userDto);

        UserDto result = userService.registerUser(userDto);

        assertThat(result).isNotNull();
        assertThat(result.getEmail()).isEqualTo(userDto.getEmail());
        verify(objectMapper).convertValue(userEntity, UserDto.class);
    }

    @Test
    void shouldThrowException_WhenEmailAlreadyExists() {
        when(objectMapper.convertValue(any(UserDto.class), eq(UserEntity.class))).thenReturn(userEntity);
        when(userRepository.save(any(UserEntity.class))).thenThrow(new DataIntegrityViolationException("Email already exists"));

        assertThrows(DataIntegrityViolationException.class, () -> userService.registerUser(userDto));
        verify(userRepository).save(any(UserEntity.class));
    }

    @Test
    void shouldAssignRolesCorrectly_whenRegisteringUser() throws PasswordDoesNotMatchException {
        when(objectMapper.convertValue(any(UserDto.class), eq(UserEntity.class))).thenReturn(userEntity);
        when(userRepository.save(any(UserEntity.class))).thenReturn(userEntity);
        when(objectMapper.convertValue(any(UserEntity.class),eq(UserDto.class))).thenReturn(userDto);

        userService.registerUser(userDto);

        verify(userRepository).save(userEntityCaptor.capture());
        assertThat(userEntityCaptor.getValue().getRoles()).isEqualTo(userDto.getRoles());
    }
    
}