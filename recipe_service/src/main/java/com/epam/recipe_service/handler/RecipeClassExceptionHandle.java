package com.epam.recipe_service.handler;

public class RecipeClassExceptionHandle extends RuntimeException{
    public RecipeClassExceptionHandle(String message){
        super(message);
    }
}
