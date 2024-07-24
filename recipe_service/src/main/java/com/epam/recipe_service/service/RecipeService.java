package com.epam.recipe_service.service;

<<<<<<< recipe_service/src/main/java/com/epam/recipe_service/service/RecipeService.java
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.handler.ResourceNotFoundException;

import java.util.List;
=======
import com.epam.recipe_service.dto.RecipeResponse;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.epam.recipe_service.dto.RecipeDto;


    

public interface RecipeService  {
    List<RecipeDto> getRecipesByName(String name) throws ResourceNotFoundException;
    List<RecipeDto> getRecipesByPreparationTime(int preparationTime) throws ResourceNotFoundException;
    RecipeResponse updateRecipe(Integer id, RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException;
}
