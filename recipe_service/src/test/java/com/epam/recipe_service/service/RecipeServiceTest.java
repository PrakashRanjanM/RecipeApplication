package com.epam.recipe_service.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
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

        RecipeEntity recipeEntity = RecipeEntity.builder()
                .category("Dessert")
                .description("A rich chocolate cake for special occasions")
                .ingredientsList(Arrays.asList("Flour", "Sugar", "Cocoa Powder", "Baking Powder", "Eggs", "Milk", "Vegetable Oil", "Vanilla Extract"))
                .name("Chocolate Cake")
                .servingSize(8)
                .preparationTime(90)
                .build();

        RecipeDto recipeDto = RecipeDto.builder()
                .category("Dessert")
                .description("A rich chocolate cake for special occasions")
                .ingredientsList(Arrays.asList("Flour", "Sugar", "Cocoa Powder", "Baking Powder", "Eggs", "Milk", "Vegetable Oil", "Vanilla Extract"))
                .name("Chocolate Cake")
                .servingSize(8)
                .preparationTime(90)
                .build();

        Mockito.when(recipeRepository.findByName(Mockito.any())).thenReturn(Optional.of(recipeEntity));
        Mockito.when(recipeRepository.save(Mockito.any())).thenReturn(recipeEntity);

        recipeService.createRecipe(recipeDto);

        Mockito.verify(recipeRepository, Mockito.times(1)).findByName(Mockito.any());
        Mockito.verify(recipeRepository, Mockito.times(1)).save(Mockito.any());


    }
}
