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
import com.epam.recipe_service.handler.RecipeException;

import java.util.List;

public interface RecipeService {
    List<RecipeEntity> getAllRecipes() throws RecipeException;

    List<RecipeEntity> getRecipesByCategory(String category) throws RecipeException;

}
>>>>>>> 2b0f9e8 (changed naming convention of test cases appropriately and created service and repository methods for GET API)
