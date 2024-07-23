package com.epam.recipe_service.test_controller;


import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.dto.RecipeResponse;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;
import com.epam.recipe_service.utils.GetTestObjects;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@SpringBootTest
@AutoConfigureMockMvc
class RecipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RecipeService recipeService;


    @Test
    void shouldReturnNotFoundStatusAndErrorMessage_whenUpdateRecipeIsCalledWithNonExistingRecipe() throws Exception {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeService.updateRecipe(any(Integer.class), any(RecipeDto.class))).thenThrow(new ResourceNotFoundException("Recipe not found"));

        mockMvc.perform(MockMvcRequestBuilders.put("/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(recipeDto)))
                .andExpect(MockMvcResultMatchers.status().isNotFound())
                .andExpect(MockMvcResultMatchers.content().string(containsString("Recipe not found")))
                .andDo(print());
    }

    @Test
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