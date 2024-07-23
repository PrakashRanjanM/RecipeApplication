package com.epam.recipe_service.test_service;


import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.dto.RecipeResponse;
import com.epam.recipe_service.entity.Recipe;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.epam.recipe_service.service.RecipeServiceImpl;
import com.epam.recipe_service.utils.GetTestObjects;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@SpringBootTest
class RecipeServiceImplTest {

    @InjectMocks
    private RecipeServiceImpl recipeService;

    @Mock
    private RecipeRepository recipeRepository;

    @Mock
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnUpdatedRecipe_whenUpdateRecipeIsCalled() throws Exception {
        Recipe recipe = GetTestObjects.getRecipeEntity();
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        RecipeResponse expectedResponse = new RecipeResponse("Recipe: " + recipeDto.getName() + " was updated Successfully!!", recipeDto);

        when(recipeRepository.findById(1)).thenReturn(Optional.of(recipe));
        when(objectMapper.convertValue(recipe, RecipeDto.class)).thenReturn(recipeDto);
        when(recipeRepository.save(any(Recipe.class))).thenReturn(recipe);

        RecipeResponse result = recipeService.updateRecipe(1, recipeDto);

        assertEquals(expectedResponse, result);
        verify(recipeRepository, times(1)).findById(1);
        verify(recipeRepository, times(1)).save(any(Recipe.class));
    }

    @Test
    void shouldThrowRecipeException_whenUpdateRecipeIsCalledWithNonExistingRecipe() {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> recipeService.updateRecipe(1, recipeDto));
    }
}
