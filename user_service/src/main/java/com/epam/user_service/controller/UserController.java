package com.epam.user_service.controller;

import com.epam.user_service.constants.UserConstants;
import com.epam.user_service.dto.LoginDto;
import com.epam.user_service.dto.TokenResponseDto;
import com.epam.user_service.dto.OtpVerificationRequestDto;
import com.epam.user_service.dto.PasswordResetRequestDto;
import com.epam.user_service.dto.UserDto;
import com.epam.user_service.feign.NotificationServiceInterface;
import com.epam.user_service.handler.InvalidOtpException;
import com.epam.user_service.handler.PasswordDoesNotMatchException;
import com.epam.user_service.handler.ResourceNotFoundException;
import com.epam.user_service.service.UserServiceImpl;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("users")
public class UserController {

    private final UserServiceImpl userService;

    private final NotificationServiceInterface notificationServiceInterface;

    UserController(UserServiceImpl userService, NotificationServiceInterface notificationServiceInterface) {
        this.userService = userService;
        this.notificationServiceInterface = notificationServiceInterface;
    }

    @PostMapping
    public ResponseEntity<UserDto> registerUser(@Valid @RequestBody UserDto userDto) throws PasswordDoesNotMatchException, MessagingException {
        return new ResponseEntity<>(userService.registerUser(userDto), HttpStatus.CREATED);
    }

    @PostMapping("login")
    public ResponseEntity<TokenResponseDto> login(@RequestBody LoginDto loginDto) {
        return new ResponseEntity<>(userService.loginUser(loginDto), HttpStatus.OK);
    }

    @PostMapping("otp")
    public ResponseEntity<String> createOtp(@RequestBody String email) throws ResourceNotFoundException, MessagingException {
        Integer otp = userService.createOtp(email);
        notificationServiceInterface.sendOtp(email, otp.toString());
        return ResponseEntity.ok(UserConstants.OTP_CREATED_MESSAGE);
    }

    @PostMapping("otp/resend")
    public ResponseEntity<String> resendOtp(@RequestBody String email) throws ResourceNotFoundException, MessagingException {
        Integer otp = userService.createOtp(email);
        notificationServiceInterface.sendOtp(email, otp.toString());
        return ResponseEntity.ok(UserConstants.OTP_RESENT_MESSAGE);
    }

    @PostMapping("otp/verification")
    public ResponseEntity<String> verifyOtp(@RequestBody OtpVerificationRequestDto request) throws InvalidOtpException {
        userService.verifyOtp(request.getEmail(), request.getOtp());
        return ResponseEntity.ok(UserConstants.OTP_VERIFIED_MESSAGE);
    }

    @PostMapping("password")
    public ResponseEntity<String> resetPassword(@RequestBody PasswordResetRequestDto request) throws ResourceNotFoundException {
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity.badRequest().body(UserConstants.PASSWORD_MISMATCH_MESSAGE);
        }

        userService.resetPassword(request.getEmail(), request.getNewPassword());
        return ResponseEntity.ok(UserConstants.PASSWORD_RESET_SUCCESS_MESSAGE);
    }
}