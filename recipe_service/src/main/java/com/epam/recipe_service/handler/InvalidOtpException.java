package com.epam.recipe_service.handler;

public class InvalidOtpException extends Exception{
    public InvalidOtpException(String message) {
        super(message);
    }
}
