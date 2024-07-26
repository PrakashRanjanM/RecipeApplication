package com.epam.recipe_service.service;


import com.epam.recipe_service.dto.UserDto;
import com.epam.recipe_service.entity.UserEntity;
import com.epam.recipe_service.handler.PasswordDoesNotMatchException;
import com.epam.recipe_service.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserRegistrationServiceImpl implements UserRegistrationService {

    UserRepository userRepository;

    ObjectMapper objectMapper;

    PasswordEncoder passwordEncoder;

    @Autowired
    UserRegistrationServiceImpl(UserRepository userRepository
            , ObjectMapper objectMapper
            ,PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.objectMapper = objectMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public ResponseEntity<UserDto> registerUser(UserDto userDto) throws PasswordDoesNotMatchException {
        if(!userDto.getPassword().equals(userDto.getConfirmPassword())){
            throw new PasswordDoesNotMatchException("Your Password and Confirm Password does not matched.");
        }

        UserEntity userEntity = objectMapper.convertValue(userDto,UserEntity.class);
        userEntity.setPassword(passwordEncoder.encode(userDto.getPassword()));

        return new ResponseEntity<>(objectMapper.convertValue(userRepository.save(userEntity),UserDto.class),HttpStatus.CREATED);
    }
}
