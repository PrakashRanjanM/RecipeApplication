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

        RecipeEntity recipeEntity = GetTestObjects.getRecipeEntity();
        when(recipeRepository.findByName(recipeEntity.getName())).thenReturn(Optional.of(recipeEntity));

        RecipeDto expectedRecipeDto = GetTestObjects.getRecipeDto();
        when(objectMapper.convertValue(recipeEntity, RecipeDto.class)).thenReturn(expectedRecipeDto);


        RecipeDto resultDto = recipeService.getRecipesByName(recipeEntity.getName());

        assertNotNull(resultDto);
        assertEquals(expectedRecipeDto, resultDto);
    }


    @Test
    void  testGetRecipesByName_throwsRecipeNotFoundException() {

        String invalidRecipeName = "InvalidRecipe";
        when(recipeRepository.findByName(invalidRecipeName)).thenReturn(Optional.empty());


        assertThrows(RecipeNotFoundException.class, () -> recipeService.getRecipesByName(invalidRecipeName));
    }


    @Test
    void  testGetRecipesByName_catchesAndRethrowsException() {

        String recipeName = "TestRecipe";
        when(recipeRepository.findByName(recipeName)).thenThrow(new RuntimeException("Failed due to some condition!"));


        Exception exception = assertThrows(RecipeNotFoundException.class, () -> recipeService.getRecipesByName(recipeName));
        assertTrue(exception.getMessage().contains("Failed to fetch recipe"));
    }
}
