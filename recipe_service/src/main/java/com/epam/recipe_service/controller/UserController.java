package com.epam.recipe_service.controller;

import com.epam.recipe_service.dto.LoginDto;
import com.epam.recipe_service.dto.TokenResponseDto;
import com.epam.recipe_service.dto.OtpVerificationRequestDto;
import com.epam.recipe_service.dto.PasswordResetRequestDto;
import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.handler.InvalidOtpException;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.EmailNotification;
import com.epam.recipe_service.service.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("users")
public class UserController {

    private final UserServiceImpl userService;
    private final EmailNotification emailNotification;


    UserController(UserServiceImpl userService, EmailNotification emailNotification){
        this.userService = userService;
        this.emailNotification=emailNotification;
    }

    @PostMapping
    public ResponseEntity<UserDto> registerUser(@Valid @RequestBody UserDto userDto) throws PasswordDoesNotMatchException {
        return new ResponseEntity<>(userService.registerUser(userDto), HttpStatus.CREATED);
    }

    @PostMapping("login")
    public ResponseEntity<TokenResponseDto> login(@RequestBody LoginDto loginDto) {
        return new ResponseEntity<>(userService.loginUser(loginDto), HttpStatus.OK);
    }

    @PostMapping("otp")
    public ResponseEntity<String> createOtp(@RequestBody String email) throws ResourceNotFoundException {
        Integer otp = userService.createOtp(email);
        emailNotification.sendOtp(email, otp.toString());
        return ResponseEntity.ok("OTP created and sent successfully to your mail account");
    }

    @PostMapping("otp/resend")
    public ResponseEntity<String> resendOtp(@RequestBody String email) throws ResourceNotFoundException {
        Integer otp = userService.createOtp(email);
        emailNotification.sendOtp(email, otp.toString());
        return ResponseEntity.ok("OTP resent successfully to your mail account");
    }

    @PostMapping("otp/verification")
    public ResponseEntity<String> verifyOtp(@RequestBody OtpVerificationRequestDto request) throws InvalidOtpException {
        userService.verifyOtp(request.getEmail(), request.getOtp());
        return ResponseEntity.ok("OTP verified");
    }

    @PostMapping("password")
    public ResponseEntity<String> resetPassword(@RequestBody PasswordResetRequestDto request) throws ResourceNotFoundException {
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity.badRequest().body("New password and confirm password do not match");
        }

        userService.resetPassword(request.getEmail(), request.getNewPassword());
        return ResponseEntity.ok("Password reset successfully");
    }


}