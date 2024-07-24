package com.epam.recipe_service.service;


import com.epam.recipe_service.repository.RecipeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;


@ExtendWith(MockitoExtension.class)
public class RecipeServiceTest {

    @Mock
    RecipeRepository recipeRepository;

    @InjectMocks
    RecipeServiceImpl recipeService;

    @Mock
            
    ObjectMapper objectMapper;

    @Test
    public void shouldCheckIf_EntitySavedSuccessfully() {

        RecipeDto recipeDto = TestObjects.getRecipeDto();
        RecipeEntity recipeEntity = TestObjects.getRecipeEntity();

        Mockito.when(recipeRepository.findByRecipeName(Mockito.any())).thenReturn(Optional.of(recipeEntity));
        Mockito.when(recipeRepository.save(Mockito.any())).thenReturn(recipeEntity);

        recipeService.createRecipe(recipeDto);

        Mockito.verify(recipeRepository, Mockito.times(1)).findByRecipeName(Mockito.any());
        Mockito.verify(recipeRepository, Mockito.times(1)).save(Mockito.any());


    }
}
