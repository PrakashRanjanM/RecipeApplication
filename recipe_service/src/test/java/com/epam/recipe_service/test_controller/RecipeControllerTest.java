package com.epam.recipe_service.test_controller;
<<<<<<< HEAD


import com.epam.recipe_service.controller.RecipeController;
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;
import com.epam.recipe_service.util.GetTestObjects;
import com.fasterxml.jackson.databind.ObjectMapper;
=======
import com.epam.recipe_service.controller.RecipeController;
import com.epam.recipe_service.entity.RecipeEntity;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;
import org.junit.jupiter.api.BeforeEach;
>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.Arrays;
<<<<<<< HEAD
import java.util.Collections;
import java.util.List;
=======
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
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

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getRecipeByName_ShouldReturnRecipes() throws Exception {
        String name = "title";
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        List<RecipeDto> recipes = Collections.singletonList(recipeDto);

        when(recipeService.getRecipesByName(name)).thenReturn(recipes);

        mockMvc.perform(get("/recipes/name?name={name}", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value(recipeDto.getName()))
                .andExpect(jsonPath("$[0].description").value(recipeDto.getDescription()))
                .andExpect(jsonPath("$[0].category").value(recipeDto.getCategory()))
                .andExpect(jsonPath("$[0].preparationTime").value(recipeDto.getPreparationTime()));
    }


    @Test
    void getRecipeByName_ShouldReturnNotFound() throws Exception {

        String name = "title";
        when(recipeService.getRecipesByName(name)).thenThrow(new ResourceNotFoundException("Recipe not found"));

        when(recipeService.updateRecipe(any(Integer.class), any(RecipeDto.class))).thenThrow(new ResourceNotFoundException("Recipe not found"));

        mockMvc.perform(get("/recipes/name?name={name}", name))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorMessage").value("Recipe not found"))
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND")); // Change here
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
    void getRecipeByPreparationTime_ShouldReturnRecipes() throws Exception {

        int time = 10;
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        List<RecipeDto> recipes = Collections.singletonList(recipeDto);

        when(recipeService.getRecipesByPreparationTime(time)).thenReturn(recipes);

        mockMvc.perform(get("/recipes/preparation-time?time={time}", time))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value(recipeDto.getName()))
                .andExpect(jsonPath("$[0].description").value(recipeDto.getDescription()))
                .andExpect(jsonPath("$[0].category").value(recipeDto.getCategory()))
                .andExpect(jsonPath("$[0].preparationTime").value(recipeDto.getPreparationTime()));
    }

    @Test
    void getRecipeByPreparationTime_ShouldReturnNotFound() throws Exception {

        int time = 10;
        when(recipeService.getRecipesByPreparationTime(time)).thenThrow(new ResourceNotFoundException("Recipe not found"));

        mockMvc.perform(get("/recipes/preparation-time?time={time}", time))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorMessage").value("Recipe not found"))
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND")); // Change here
    }
    @Test
    void shouldReturnNotFoundStatusAndErrorMessage_whenUpdateRecipeIsCalledWithNonExistingRecipe() throws Exception {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeService.updateRecipe(any(Integer.class), any(RecipeDto.class)))
                .thenThrow(new ResourceNotFoundException("Recipe not found"));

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

        when(recipeService.updateRecipe(any(Integer.class), any(RecipeDto.class)))
                .thenThrow(new RuntimeException("Internal server error"));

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

        when(recipeService.updateRecipe(any(Integer.class), any(RecipeDto.class))).thenReturn(recipeDto);

        mockMvc.perform(MockMvcRequestBuilders.put("/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(recipeDto)))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(new ObjectMapper().writeValueAsString(recipeDto)))
                .andDo(print());
    }


    @Test
    void shouldReturnsCreatedStatus_whenRecipeIsAdded() throws Exception {

        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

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

        RecipeDto recipeDto = GetTestObjects.getInvalidRecipeDto();

        mockMvc.perform(MockMvcRequestBuilders
                        .post("/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(recipeDto)))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }


    @Test
    void shouldReturnAllRecipes_whenGetAllRecipesIsCalled() throws Exception {

        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        List<RecipeDto> recipeDtos = Arrays.asList(recipeDto, recipeDto);

        when(recipeService.getAllRecipes()).thenReturn(recipeDtos);

        mockMvc.perform(get("/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name").value(recipeDto.getName()))
                .andExpect(jsonPath("$[0].description").value(recipeDto.getDescription()))
                .andExpect(jsonPath("$[0].category").value(recipeDto.getCategory()))
                .andExpect(jsonPath("$[0].preparationTime").value(recipeDto.getPreparationTime()));
    }

    @Test
    void shouldReturnEmptyList_whenNoRecipesFound() throws Exception {

        List<RecipeDto> recipeDtos = Collections.emptyList();

        when(recipeService.getAllRecipes()).thenReturn(recipeDtos);

        mockMvc.perform(get("/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void shouldReturnRecipesByCategory_whenGetRecipesByCategoryIsCalled() throws Exception {

        String category = "Test";
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        List<RecipeDto> recipeDtos = Arrays.asList(recipeDto, recipeDto);

        when(recipeService.getRecipesByCategory(category)).thenReturn(recipeDtos);

        mockMvc.perform(get("/recipes/category?category={category}", category))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name").value(recipeDto.getName()))
                .andExpect(jsonPath("$[0].description").value(recipeDto.getDescription()))
                .andExpect(jsonPath("$[0].category").value(recipeDto.getCategory()))
                .andExpect(jsonPath("$[0].preparationTime").value(recipeDto.getPreparationTime()));
    }

    @Test
    void shouldReturnEmptyList_whenNoRecipesFoundByCategory() throws Exception {

        String category = "Test";
        List<RecipeDto> recipeDtos = Collections.emptyList();

        when(recipeService.getRecipesByCategory(category)).thenReturn(recipeDtos);

        mockMvc.perform(get("/recipes/category?category={category}", category))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
=======
    void shouldReturnAllRecipes_whenGetAllRecipesIsCalled() throws RecipeException {
=======
    void getAllRecipes() throws ResourceNotFoundException {
>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
        when(recipeService.getAllRecipes()).thenReturn(Arrays.asList(recipeEntity, recipeEntity));
        ResponseEntity<Map<String, Object>> response = recipeController.getAllRecipes();
        assertEquals("Successfully retrieved 2 recipes.", response.getBody().get("message"));
        assertEquals(2, ((List)response.getBody().get("recipes")).size());
    }

    @Test
    void getAllRecipes_noRecipes() throws ResourceNotFoundException {
        when(recipeService.getAllRecipes()).thenReturn(Collections.emptyList());
        ResponseEntity<Map<String, Object>> response = recipeController.getAllRecipes();
        assertEquals("Successfully retrieved 0 recipes.", response.getBody().get("message"));
        assertEquals(0, ((List)response.getBody().get("recipes")).size());
    }

    @Test
    void getRecipesByCategory() throws ResourceNotFoundException {
        when(recipeService.getRecipesByCategory("Test")).thenReturn(Arrays.asList(recipeEntity, recipeEntity));
        ResponseEntity<Map<String, Object>> response = recipeController.getRecipesByCategory("Test");
        assertEquals("2 recipes found under category: Test", response.getBody().get("message"));
        assertEquals(2, ((List)response.getBody().get("recipes")).size());
    }

    @Test
    void getRecipesByCategory_noRecipes() throws ResourceNotFoundException {
        when(recipeService.getRecipesByCategory("Test")).thenReturn(Collections.emptyList());
<<<<<<< HEAD
        ResponseEntity<String> response = recipeController.getRecipesByCategory("Test");
        assertEquals("0 recipes found under category: Test", response.getBody());
>>>>>>> 2b0f9e8 (changed naming convention of test cases appropriately and created service and repository methods for GET API)
=======
        ResponseEntity<Map<String, Object>> response = recipeController.getRecipesByCategory("Test");
        assertEquals("0 recipes found under category: Test", response.getBody().get("message"));
        assertEquals(0, ((List)response.getBody().get("recipes")).size());
>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
    }
}

