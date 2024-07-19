package com.epam.recipe_service.controller;


import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.handler.PasswordDoesNotMatch;
import com.epam.recipe_service.service.UserRegistrationServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("users")
public class UserRegistrationController {

    private final UserRegistrationServiceImpl userRegistrationService;

    UserRegistrationController(UserRegistrationServiceImpl userRegistrationService){
        this.userRegistrationService = userRegistrationService;
    }

    @PostMapping
    public ResponseEntity<UserDto> registerUser(@Valid @RequestBody UserDto userDto) throws PasswordDoesNotMatch {
        return userRegistrationService.registerUser(userDto);
    }



}