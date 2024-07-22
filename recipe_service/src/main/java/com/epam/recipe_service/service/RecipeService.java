package com.epam.recipe_service.service;

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.handler.ResourceNotFoundException;

import java.util.List;

public interface RecipeService  {
    List<RecipeDto> getRecipesByName(String name) throws ResourceNotFoundException;
    List<RecipeDto> getRecipesByPreparationTime(int preparationTime) throws ResourceNotFoundException;
}
