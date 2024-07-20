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
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserRegistrationServiceImpl implements UserRegistrationService {

    UserRepository userRepository;

    ObjectMapper objectMapper;

    @Autowired
    UserRegistrationServiceImpl(UserRepository userRepository, ObjectMapper objectMapper){
        this.userRepository = userRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public ResponseEntity<UserDto> registerUser(UserDto userDto) throws PasswordDoesNotMatchException {
        UserDto userDto1;


        if(!userDto.getPassword().equals(userDto.getConfirmPassword())){
            throw new PasswordDoesNotMatchException("Your Password and Confirm Password does not matched.");
        }else{
            UserEntity userEntity = objectMapper.convertValue(userDto,UserEntity.class);
            userEntity.setPassword(userDto.getPassword());
            userDto1 = objectMapper.convertValue(userRepository.save(userEntity),UserDto.class);
        }
        return new ResponseEntity<>(userDto1,HttpStatus.CREATED);

    }
}
