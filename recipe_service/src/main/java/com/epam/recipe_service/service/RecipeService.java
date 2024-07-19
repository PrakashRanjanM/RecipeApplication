package com.epam.recipe_service.service;

import com.epam.recipe_service.dto.RecipeResponse;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.epam.recipe_service.dto.RecipeDto;

public interface RecipeService {

    RecipeResponse updateRecipe(Integer id, RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException;

}
