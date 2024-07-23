package com.epam.recipe_service.service;

<<<<<<< HEAD
import com.epam.recipe_service.dto.RecipeDto;
=======
import com.epam.recipe_service.dto.RecipeResponse;
>>>>>>> 0a57f52 (refactoring of test cases)
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.fasterxml.jackson.databind.JsonMappingException;


<<<<<<< HEAD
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
public interface RecipeService {
    RecipeResponse getAllRecipes() throws ResourceNotFoundException;

    RecipeResponse getRecipesByCategory(String category) throws ResourceNotFoundException;
}
>>>>>>> 0a57f52 (refactoring of test cases)
