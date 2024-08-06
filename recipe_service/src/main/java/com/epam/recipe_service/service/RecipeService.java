package com.epam.recipe_service.service;

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.fasterxml.jackson.databind.JsonMappingException;


import java.util.List;

public interface RecipeService  {
    List<RecipeDto> getRecipesByName(String name) throws ResourceNotFoundException;
    List<RecipeDto> getRecipesByPreparationTime(int preparationTime) throws ResourceNotFoundException;
    RecipeDto updateRecipe(Integer id, RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException;
    RecipeDto createRecipe(RecipeDto recipeDto);
    List<RecipeDto> getAllRecipes() throws ResourceNotFoundException;
    List<RecipeDto> getRecipesByCategory(String category) throws ResourceNotFoundException;
    RecipeDto getRecipeById(int id) throws ResourceNotFoundException;
    List<RecipeDto> getRecipesByTag(String tag) throws ResourceNotFoundException;
    void deleteRecipeById(Integer recipeId);
    void deleteRecipesByCategory(String category) throws ResourceNotFoundException;


}


