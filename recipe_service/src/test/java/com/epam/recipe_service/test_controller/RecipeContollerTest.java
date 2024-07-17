package com.epam.recipe_service.test_controller;


import com.epam.recipe_service.util.GetTestObjects;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@ExtendWith(MockitoExtension.class)
class RecipeControllerTest {

    @InjectMocks
    private RecipeController recipeController;

    @Mock
    private RecipeService recipeService;

    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();


    @Test
    void  testGetRecipeByName_ReturnsRecipeDto() throws Exception {
        // Arrange
        RecipeDto expectedRecipeDto = GetTestObjects.getRecipeDto();
        when(recipeService.getRecipesByName(expectedRecipeDto.getName())).thenReturn(expectedRecipeDto);

        mockMvc = MockMvcBuilders.standaloneSetup(recipeController).build();

        // Act & Assert
        mockMvc.perform(get("/recipes/{name}", expectedRecipeDto.getName())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(expectedRecipeDto)));
    }

    //called with an invalid recipe name
    @Test
    void testGetRecipeByName_ThrowsException() throws Exception {
        // Arrange
        String invalidRecipeName = "InvalidRecipe";
        when(recipeService.getRecipesByName(invalidRecipeName))
                .thenThrow(new RecipeNotFoundException("Recipe with name " + invalidRecipeName + " not found"));

        mockMvc = MockMvcBuilders.standaloneSetup(recipeController).build();

        // Act & Assert
        mockMvc.perform(get("/recipes/{name}", invalidRecipeName)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound()) // use isNotFound to check for 404 status code
                .andExpect(result -> assertInstanceOf(RecipeNotFoundException.class, result.getResolvedException()))
                .andExpect(result -> assertEquals("Recipe with name InvalidRecipe not found",
                        result.getResolvedException().getMessage()));
    }
}
