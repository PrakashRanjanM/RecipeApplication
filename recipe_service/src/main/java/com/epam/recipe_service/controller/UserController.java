package com.epam.recipe_service.controller;


import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.service.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("users")
public class UserController {

    private final UserServiceImpl userService;

    UserController(UserServiceImpl userService){
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserDto> registerUser(@Valid @RequestBody UserDto userDto) throws PasswordDoesNotMatchException {
        return new ResponseEntity<>(userService.registerUser(userDto), HttpStatus.CREATED);
    }
}