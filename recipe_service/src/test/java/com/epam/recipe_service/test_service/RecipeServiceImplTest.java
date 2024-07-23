package com.epam.recipe_service.test_service;


import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.epam.recipe_service.service.RecipeServiceImpl;
import com.epam.recipe_service.utils.GetTestObjects;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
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

        when(recipeRepository.findById(1)).thenReturn(Optional.of(recipe));
        when(objectMapper.updateValue(recipe, recipeDto)).thenReturn(recipe);
        when(recipeRepository.save(any(Recipe.class))).thenReturn(recipe);
        when(objectMapper.convertValue(recipe, RecipeDto.class)).thenReturn(recipeDto);

        RecipeDto result = recipeService.updateRecipe(1, recipeDto);

        assertEquals(recipeDto, result);
        verify(recipeRepository, times(1)).findById(1);
        verify(recipeRepository, times(1)).save(any(Recipe.class));
    }

    @Test
    void shouldThrowResourceNotFoundException_whenUpdateRecipeIsCalledWithNonExistingRecipe() {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> recipeService.updateRecipe(1, recipeDto));
    }

    @Test
    void shouldThrowJsonMappingException_whenUpdateRecipeIsCalledWithInvalidData() throws JsonMappingException {
        Recipe recipe = GetTestObjects.getRecipeEntity();
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeRepository.findById(1)).thenReturn(Optional.of(recipe));
        when(objectMapper.updateValue(recipe, recipeDto)).thenThrow(JsonMappingException.class);

        assertThrows(JsonMappingException.class, () -> recipeService.updateRecipe(1, recipeDto));
    }
}