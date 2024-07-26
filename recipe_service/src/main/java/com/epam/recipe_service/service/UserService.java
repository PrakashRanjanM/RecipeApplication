package com.epam.recipe_service.service;


import com.epam.recipe_service.dto.LoginDto;
import com.epam.recipe_service.dto.TokenResponseDto;
import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.handler.InvalidOtpException;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.handler.ResourceNotFoundException;

public interface UserService {
    public UserDto registerUser(UserDto userDto) throws PasswordDoesNotMatchException;
    public TokenResponseDto loginUser(LoginDto loginDto);
    public Integer createOtp(String email) throws ResourceNotFoundException;
    public void verifyOtp(String email, Integer otp) throws InvalidOtpException;
    public void resetPassword(String email,String newPassword) throws ResourceNotFoundException;
}
