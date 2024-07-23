package com.epam.recipe_service.service;

import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.epam.recipe_service.dto.RecipeDto;

public interface RecipeService {

    RecipeDto updateRecipe(Integer id, RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException;

}
