package com.epam.recipe_service.service;


import com.epam.recipe_service.dto.LoginDto;
import com.epam.recipe_service.dto.TokenResponseDto;
import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.entity.PasswordResetToken;
import com.epam.recipe_service.entity.UserEntity;
import com.epam.recipe_service.handler.InvalidOtpException;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.ResetPasswordTokenRepository;
import com.epam.recipe_service.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

   private final UserRepository userRepository;

   private final ObjectMapper objectMapper;

   private final EmailNotification emailNotification;

   private final PasswordEncoder passwordEncoder;

   private final AuthenticationManager authenticationManager;

   private final ResetPasswordTokenRepository resetPasswordTokenRepository;

    TokenService tokenService;


    UserServiceImpl(UserRepository userRepository,
            ObjectMapper objectMapper,
            EmailNotification emailNotification,
            PasswordEncoder passwordEncoder,
                    AuthenticationManager authenticationManager,
                    TokenService tokenService,
                    ResetPasswordTokenRepository resetPasswordTokenRepository){

        this.userRepository = userRepository;
        this.objectMapper = objectMapper;
        this.passwordEncoder = passwordEncoder;
        this.emailNotification = emailNotification;
        this.authenticationManager = authenticationManager;
        this.tokenService= tokenService;
        this.resetPasswordTokenRepository=resetPasswordTokenRepository;
    }

    private Integer generateRandomOtp() {
        Random random = new Random();
        return 100000 + random.nextInt(900000);
    }

    @Override
    public UserDto registerUser(UserDto userDto) throws PasswordDoesNotMatchException {
        if(!userDto.getPassword().equals(userDto.getConfirmPassword())){
            throw new PasswordDoesNotMatchException("Your Password and Confirm Password does not matched.");
        }

        UserEntity userEntity = objectMapper.convertValue(userDto,UserEntity.class);
        userEntity.setPassword(passwordEncoder.encode(userDto.getPassword()));

        userDto = objectMapper.convertValue(userRepository.save(userEntity),UserDto.class);

        emailNotification.sendNotification(userDto.getEmail());
        return userDto;
    }

    @Override
    public TokenResponseDto loginUser(LoginDto loginDto) {

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                loginDto.getUserName(), loginDto.getPassword());

        String token =  tokenService.generateToken(authenticationManager.authenticate(authentication));

        return new TokenResponseDto(token,"Bearer");
    }

    @Transactional
    @Override
    public Integer createOtp(String email) throws ResourceNotFoundException {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        Integer otp = null;
        if (user != null) {
            resetPasswordTokenRepository.deleteByEmail(email);
            otp = generateRandomOtp();

            PasswordResetToken passwordResetToken = PasswordResetToken.builder()
                    .email(email)
                    .otp(otp)
                    .otpExpiryTime(LocalDateTime.now().plusMinutes(5))
                    .build();
            resetPasswordTokenRepository.save(passwordResetToken);
        }
        return otp;
    }

    @Override
    public void verifyOtp(String email, Integer otp) throws InvalidOtpException {
        PasswordResetToken passwordResetToken = resetPasswordTokenRepository.findByEmail(email)
                .filter(token -> Objects.equals(otp, token.getOtp()))
                .orElseThrow(() -> new InvalidOtpException("Invalid OTP"));

        if (passwordResetToken.getOtpExpiryTime().isBefore(LocalDateTime.now())) {
            throw new InvalidOtpException("OTP expired");
        }

    }

    @Override
    public void resetPassword(String email, String newPassword) throws ResourceNotFoundException {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        PasswordResetToken passwordResetToken = resetPasswordTokenRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Password reset token not found"));
       resetPasswordTokenRepository.delete(passwordResetToken);

    }


}

