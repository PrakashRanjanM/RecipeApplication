package com.epam.user_service.service;


import com.epam.user_service.dto.LoginDto;
import com.epam.user_service.dto.TokenResponseDto;
import com.epam.user_service.dto.UserDto;
import com.epam.user_service.handler.InvalidOtpException;
import com.epam.user_service.handler.PasswordDoesNotMatchException;
import com.epam.user_service.handler.ResourceNotFoundException;
import jakarta.mail.MessagingException;

public interface UserService {
    public UserDto registerUser(UserDto userDto) throws PasswordDoesNotMatchException, MessagingException;
    public TokenResponseDto loginUser(LoginDto loginDto);
    public Integer createOtp(String email) throws ResourceNotFoundException;
    public void verifyOtp(String email, Integer otp) throws InvalidOtpException;
    public void resetPassword(String email,String newPassword) throws ResourceNotFoundException;
}
