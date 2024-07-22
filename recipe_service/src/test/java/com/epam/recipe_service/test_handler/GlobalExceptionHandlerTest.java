package com.epam.recipe_service.test_handler;

import com.epam.recipe_service.controller.RecipeController;
import com.epam.recipe_service.handler.GlobalExceptionHandler;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class GlobalExceptionHandlerTest {

    @Mock
    private RecipeService recipeService;

    @InjectMocks
    private RecipeController recipeController;

    @Test
    public void shouldReturnNotFoundStatus_whenGetAllRecipesIsCalledWithNonExistingRecipes() throws Exception {
        when(recipeService.getAllRecipes()).thenThrow(new ResourceNotFoundException("Not found"));

        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(recipeController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        mockMvc.perform(get("/recipes")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    public void shouldReturnInternalServerError_whenGetAllRecipesIsCalledAndGeneralErrorOccurs() throws Exception {
        when(recipeService.getAllRecipes()).thenThrow(new RuntimeException("Error"));

        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(recipeController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        mockMvc.perform(get("/recipes")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError());
    }
}