package com.epam.recipe_service.handler;

public class PasswordDoesNotMatchException extends Exception {

    public PasswordDoesNotMatchException(String message){
        super(message);
    }
}