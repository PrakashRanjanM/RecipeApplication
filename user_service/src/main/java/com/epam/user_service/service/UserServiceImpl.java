package com.epam.user_service.service;

import com.epam.user_service.constants.UserConstants;
import com.epam.user_service.dto.LoginDto;
import com.epam.user_service.dto.TokenResponseDto;
import com.epam.user_service.dto.UserDto;
import com.epam.user_service.entity.PasswordResetToken;
import com.epam.user_service.entity.UserEntity;
import com.epam.user_service.feign.NotificationServiceInterface;
import com.epam.user_service.handler.InvalidOtpException;
import com.epam.user_service.handler.PasswordDoesNotMatchException;
import com.epam.user_service.handler.ResourceNotFoundException;
import com.epam.user_service.repository.ResetPasswordTokenRepository;
import com.epam.user_service.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.mail.MessagingException;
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
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final ResetPasswordTokenRepository resetPasswordTokenRepository;
    private final TokenService tokenService;
    private final NotificationServiceInterface notificationServiceInterface;

    public UserServiceImpl(UserRepository userRepository, ObjectMapper objectMapper,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager, TokenService tokenService,
                           ResetPasswordTokenRepository resetPasswordTokenRepository, NotificationServiceInterface notificationServiceInterface) {
        this.userRepository = userRepository;
        this.objectMapper = objectMapper;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
        this.resetPasswordTokenRepository = resetPasswordTokenRepository;
        this.notificationServiceInterface = notificationServiceInterface;
    }

    private Integer generateRandomOtp() {
        Random random = new Random();
        return 100000 + random.nextInt(900000);
    }

    @Override
    public UserDto registerUser(UserDto userDto) throws PasswordDoesNotMatchException, MessagingException {
        if (!userDto.getPassword().equals(userDto.getConfirmPassword())) {
            throw new PasswordDoesNotMatchException(UserConstants.PASSWORD_MISMATCH_ERROR);
        }
        UserEntity userEntity = objectMapper.convertValue(userDto, UserEntity.class);
        userEntity.setPassword(passwordEncoder.encode(userDto.getPassword()));
        userDto = objectMapper.convertValue(userRepository.save(userEntity), UserDto.class);
        notificationServiceInterface.sendWelcomeNotification(userDto.getEmail());
        return userDto;
    }

    @Override
    public TokenResponseDto loginUser(LoginDto loginDto) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                loginDto.getUserName(), loginDto.getPassword());
        String token = tokenService.generateToken(authenticationManager.authenticate(authentication));
        return new TokenResponseDto(token, UserConstants.TOKEN_TYPE);
    }

    @Transactional
    @Override
    public Integer createOtp(String email) throws ResourceNotFoundException {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(UserConstants.USER_NOT_FOUND_ERROR));
        Integer otp = generateRandomOtp();
        PasswordResetToken passwordResetToken = PasswordResetToken.builder()
                .email(email)
                .otp(otp)
                .otpExpiryTime(LocalDateTime                                                                                                                                                                      .now().plusMinutes(UserConstants.OTP_EXPIRY_MINUTES))
                .build();
        resetPasswordTokenRepository.save(passwordResetToken);
        return otp;
    }

    @Override
    public void verifyOtp(String email, Integer otp) throws InvalidOtpException {
        PasswordResetToken passwordResetToken = resetPasswordTokenRepository.findByEmail(email)
                .filter(token -> Objects.equals(otp, token.getOtp()))
                .orElseThrow(() -> new InvalidOtpException(UserConstants.INVALID_OTP_ERROR));
        if (passwordResetToken.getOtpExpiryTime().isBefore(LocalDateTime.now())) {
            throw new InvalidOtpException(UserConstants.OTP_EXPIRED_ERROR);
        }
    }

    @Override
    public void resetPassword(String email, String newPassword) throws ResourceNotFoundException {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(UserConstants.USER_NOT_FOUND_ERROR));
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        PasswordResetToken passwordResetToken = resetPasswordTokenRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(UserConstants.PASSWORD_RESET_TOKEN_NOT_FOUND_ERROR));
        resetPasswordTokenRepository.delete(passwordResetToken);
    }
}