package com.epam.recipe_service.service;


import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;

public interface UserService {
    UserDto registerUser(UserDto userDto) throws PasswordDoesNotMatchException;
}
