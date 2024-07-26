package com.epam.recipe_service.service;


import com.epam.recipe_service.dto.LoginDto;
import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.entity.UserEntity;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    UserRepository userRepository;

    ObjectMapper objectMapper;

    EmailService emailService;

    PasswordEncoder passwordEncoder;

    AuthenticationManager authenticationManager;


    UserServiceImpl(UserRepository userRepository,
                    ObjectMapper objectMapper,
                    EmailService emailService,
                    PasswordEncoder passwordEncoder,
                    AuthenticationManager authenticationManager){
        this.userRepository = userRepository;
        this.objectMapper = objectMapper;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
        this.authenticationManager = authenticationManager;

    }

    @Override
    public UserDto registerUser(UserDto userDto) throws PasswordDoesNotMatchException {
        if(!userDto.getPassword().equals(userDto.getConfirmPassword())){
            throw new PasswordDoesNotMatchException("Your Password and Confirm Password does not matched.");
        }

        UserEntity userEntity = objectMapper.convertValue(userDto,UserEntity.class);
        userEntity.setPassword(passwordEncoder.encode(userDto.getPassword()));

        userDto = objectMapper.convertValue(userRepository.save(userEntity),UserDto.class);

        emailService.sendEmail(userEntity.getEmail(),
                "Welcome to Recipe services",
                "Thank you to registering with Recipe Platform");
        return userDto;
    }

    @Override
    public String loginUser(LoginDto loginDto) {

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                loginDto.getUserName(), loginDto.getPassword());


        if(authenticationManager.authenticate(authentication).isAuthenticated()){
            return "User login successfully";
        }

        return "User login failed";
    }
}
