package com.epam.recipe_service.test_service;


import com.epam.recipe_service.entity.UserEntity;
import com.epam.recipe_service.repository.UserRepository;
import com.epam.recipe_service.service.CustomUserDetailsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
class CustomUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CustomUserDetailsService userDetailsService;

    private UserEntity userEntity;

    @BeforeEach
    void setUp() {
        // Setup a mock user entity
        userEntity = new UserEntity(
                1, // id
                "John", // firstName
                "Doe", // lastName
                "john.doe@example.com", // email
                "1234567890", // phoneNumber
                "password", // password
                "ROLE_USER,ROLE_ADMIN" // roles
        );
    }

    @Test
    void loadUserByUsername_UserExists_ReturnsUserDetails() {
        // Given
        String email = userEntity.getEmail();
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(userEntity));

        // When
        UserDetails loadedUser = userDetailsService.loadUserByUsername(email);

        // Then
        assertNotNull(loadedUser, "The loaded user should not be null");
        assertEquals(email, loadedUser.getUsername(), "Emails should match");
        assertTrue(loadedUser.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_USER")), "Should have ROLE_USER authority");
        assertTrue(loadedUser.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN")), "Should have ROLE_ADMIN authority");
    }

    @Test
    void loadUserByUsername_UserDoesNotExist_ThrowsUsernameNotFoundException() {
        // Given
        String email = "nonexistent@example.com";
        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(UsernameNotFoundException.class, () -> userDetailsService.loadUserByUsername(email),
                "Should throw UsernameNotFoundException for a nonexistent user");
    }
}