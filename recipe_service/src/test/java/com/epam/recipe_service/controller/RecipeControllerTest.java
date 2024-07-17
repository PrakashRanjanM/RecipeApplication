package com.epam.recipe_service.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.Arrays;


@WebMvcTest
@AutoConfigureMockMvc
class RecipeControllerTest {

    @MockBean
    RecipeService recipeService;

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void shouldReturnsCreatedStatus_whenRecipeIsAdded() throws Exception {


        RecipeDto recipeDto = RecipeDto.builder()
                .name("Chocolate Cake")
                .description("A rich chocolate cake for special occasions")
                .category("Dessert")
                .ingredientsList(Arrays.asList("Flour", "Sugar", "Cocoa Powder", "Baking Powder", "Eggs", "Milk", "Vegetable Oil", "Vanilla Extract"))
                .preparationTime(90)
                .servingSize(8)
                .build();

        Mockito.when(recipeService.createRecipe(Mockito.any(RecipeDto.class))).thenReturn(recipeDto);

        mockMvc.perform(MockMvcRequestBuilders
                        .post("/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(recipeDto)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(recipeDto)));

        Mockito.verify(recipeService, Mockito.times(1)).createRecipe(Mockito.any());
    }

    @Test
    void shouldReturnBadRequestStatus_WithInvalidRecipeDto() throws Exception {

        RecipeDto recipeDto = RecipeDto.builder()
                .name("Chocolate Cake")
                .description("A rich chocolate cake for special occasions")
                .category("")
                .ingredientsList(Arrays.asList("Flour", "Sugar", "Cocoa Powder", "Baking Powder", "Eggs", "Milk", "Vegetable Oil", "Vanilla Extract"))
                .preparationTime(90)
                .servingSize(8)
                .build();


        mockMvc.perform(MockMvcRequestBuilders
                        .post("/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(recipeDto)))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());

    }

}
