package com.epam.recipe_service.test_controller;

import com.epam.recipe_service.controller.RecipeController;
import com.epam.recipe_service.dto.RecipeDto;

import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;
import com.epam.recipe_service.util.GetTestObjects;



import com.epam.recipe_service.dto.RecipeResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;


import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(controllers = RecipeController.class)
class RecipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RecipeService recipeService;


    @Test
    void getRecipeByName_ShouldReturnRecipes() throws Exception {
        String name = "title";
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        List<RecipeDto> recipes = Collections.singletonList(recipeDto);

        when(recipeService.getRecipesByName(name)).thenReturn(recipes);

        mockMvc.perform(get("/recipes/{name}", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value(recipeDto.getName()))
                .andExpect(jsonPath("$[0].description").value(recipeDto.getDescription()))
                .andExpect(jsonPath("$[0].category").value(recipeDto.getCategory()))
                .andExpect(jsonPath("$[0].preparationTime").value(recipeDto.getPreparationTime()))
                .andExpect(jsonPath("$[0].servingSize").value(recipeDto.getServingSize()));
    }


    @Test
    void getRecipeByName_ShouldReturnNotFound() throws Exception {

        String name = "title";
        when(recipeService.getRecipesByName(name)).thenThrow(new ResourceNotFoundException("Recipe not found"));

        when(recipeService.updateRecipe(any(Integer.class), any(RecipeDto.class))).thenThrow(new ResourceNotFoundException("Recipe not found"));

        mockMvc.perform(get("/recipes/{name}", name))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorMessage").value("Recipe not found"))
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND")); // Change here
    }

    @Test
    void getRecipeByPreparationTime_ShouldReturnRecipes() throws Exception {

        int time = 10;
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        List<RecipeDto> recipes = Collections.singletonList(recipeDto);

        when(recipeService.getRecipesByPreparationTime(time)).thenReturn(recipes);

        mockMvc.perform(get("/recipes/preparation-time/{time}", time))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value(recipeDto.getName()))
                .andExpect(jsonPath("$[0].description").value(recipeDto.getDescription()))
                .andExpect(jsonPath("$[0].category").value(recipeDto.getCategory()))
                .andExpect(jsonPath("$[0].preparationTime").value(recipeDto.getPreparationTime()))
                .andExpect(jsonPath("$[0].servingSize").value(recipeDto.getServingSize()));
    }

    @Test
    void getRecipeByPreparationTime_ShouldReturnNotFound() throws Exception {

        int time = 10;
        when(recipeService.getRecipesByPreparationTime(time)).thenThrow(new ResourceNotFoundException("Recipe not found"));

        mockMvc.perform(get("/recipes/preparation-time/{time}", time))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorMessage").value("Recipe not found"))
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND")); // Change here
    }

    void shouldReturnInternalServerErrorAndErrorMessage_whenUpdateRecipeIsCalledAndServiceThrowsException() throws Exception {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeService.updateRecipe(any(Integer.class), any(RecipeDto.class))).thenThrow(new RuntimeException("Internal server error"));

        mockMvc.perform(MockMvcRequestBuilders.put("/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(recipeDto)))
                .andExpect(MockMvcResultMatchers.status().isInternalServerError())
                .andExpect(MockMvcResultMatchers.content().string(containsString("Internal server error")))
                .andDo(print());
    }


    @Test
    void shouldReturnOkStatusAndUpdatedRecipe_whenUpdateRecipeIsCalledWithValidIdAndRecipeDto() throws Exception {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        RecipeResponse recipeResponse = new RecipeResponse("Recipe updated successfully", recipeDto);

        when(recipeService.updateRecipe(any(Integer.class), any(RecipeDto.class))).thenReturn(recipeResponse);

        mockMvc.perform(MockMvcRequestBuilders.put("/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(recipeDto)))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(new ObjectMapper().writeValueAsString(recipeResponse)))
                .andDo(print());
    }
}
