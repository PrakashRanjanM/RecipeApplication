package com.epam.recipe_service.service;


import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import org.springframework.http.ResponseEntity;

public interface UserRegistrationService {
    public ResponseEntity<UserDto> registerUser(UserDto userDto) throws PasswordDoesNotMatchException;
}
