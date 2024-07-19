package com.epam.recipe_service.service;

<<<<<<< HEAD
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.fasterxml.jackson.databind.JsonMappingException;

import com.epam.recipe_service.dto.RecipeDto;

import java.util.List;



    

public interface RecipeService  {
    List<RecipeDto> getRecipesByName(String name) throws ResourceNotFoundException;
    List<RecipeDto> getRecipesByPreparationTime(int preparationTime) throws ResourceNotFoundException;
    RecipeDto updateRecipe(Integer id, RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException;
    RecipeDto createRecipe(RecipeDto recipeDto);
    List<RecipeDto> getAllRecipes() throws ResourceNotFoundException;
    List<RecipeDto> getRecipesByCategory(String category) throws ResourceNotFoundException;
}
=======
import com.epam.recipe_service.entity.RecipeEntity;
import com.epam.recipe_service.handler.ResourceNotFoundException;

import java.util.List;

public interface RecipeService {
    List<RecipeEntity> getAllRecipes() throws ResourceNotFoundException;

    List<RecipeEntity> getRecipesByCategory(String category) throws ResourceNotFoundException;

}
<<<<<<< HEAD
>>>>>>> 2b0f9e8 (changed naming convention of test cases appropriately and created service and repository methods for GET API)
=======
>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
