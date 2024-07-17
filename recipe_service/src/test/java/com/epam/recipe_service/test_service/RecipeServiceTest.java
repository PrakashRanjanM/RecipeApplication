package com.epam.recipe_service.test_service;


import com.epam.recipe_service.util.GetTestObjects;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RecipeServiceTest {

    @Mock
    private RecipeRepository recipeRepository;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private RecipeServiceImpl recipeService;

    @Test
    void testGetRecipesByName_throwsException() {
        // Arrange
        RecipeEntity recipeEntity = GetTestObjects.getRecipeEntity();
        when(recipeRepository.findByName(recipeEntity.getName())).thenReturn(Optional.of(recipeEntity));

        RecipeDto expectedRecipeDto = GetTestObjects.getRecipeDto();
        when(objectMapper.convertValue(recipeEntity, RecipeDto.class)).thenReturn(expectedRecipeDto);

        // Act
        RecipeDto resultDto = recipeService.getRecipesByName(recipeEntity.getName());

        // Assert
        assertNotNull(resultDto);
        assertEquals(expectedRecipeDto, resultDto);
    }

    // tested with invalid recipe name
    @Test
    void  testGetRecipesByName_throwsRecipeNotFoundException() {
        // Arrange
        String invalidRecipeName = "InvalidRecipe";
        when(recipeRepository.findByName(invalidRecipeName)).thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(RecipeNotFoundException.class, () -> recipeService.getRecipesByName(invalidRecipeName));
    }

    //encounters an unexpected exception
    @Test
    void  testGetRecipesByName_catchesAndRethrowsException() {
        // Arrange
        String recipeName = "TestRecipe";
        when(recipeRepository.findByName(recipeName)).thenThrow(new RuntimeException("Failed due to some condition!"));

        // Act and Assert
        Exception exception = assertThrows(RecipeNotFoundException.class, () -> recipeService.getRecipesByName(recipeName));
        assertTrue(exception.getMessage().contains("Failed to fetch recipe"));
    }
}
