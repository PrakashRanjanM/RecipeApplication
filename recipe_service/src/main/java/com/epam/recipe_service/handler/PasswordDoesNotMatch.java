package com.epam.recipe_service.handler;

public class PasswordDoesNotMatch extends Exception {

    public PasswordDoesNotMatch(String message){
        super(message);
    }
}