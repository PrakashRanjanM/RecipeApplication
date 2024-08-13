package com.epam.recipe_service.test_controller;


import com.epam.recipe_service.constants.RecipeConstants;
import com.epam.recipe_service.controller.RecipeController;
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.handler.RecipeClassExceptionHandle;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;
import com.epam.recipe_service.util.GetTestObjects;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@ExtendWith(SpringExtension.class)
@WebMvcTest(RecipeController.class)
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
        when(recipeService.getRecipesByName(name)).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/recipes/name?name={name}", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", Matchers.hasSize(0)));
    }

    @Test
    void getRecipeByPreparationTime_ShouldReturnRecipes() throws Exception {
        int time = 10;
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        List<RecipeDto> recipes = Collections.singletonList(recipeDto);

        when(recipeService.getRecipesByPreparationTime(time)).thenReturn(recipes);

        mockMvc.perform(get("/recipes/preparation-time?preparationTime={time}", time))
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

        mockMvc.perform(get("/recipes/preparation-time?preparationTime={time}", time))
                .andExpect(status().isNotFound()) // Ensure the correct response status set by your handler
                .andExpect(jsonPath("$.errorMessage").value("Recipe not found"));
    }

    @Test
    void shouldReturnNotFoundStatusAndErrorMessage_whenUpdateRecipeIsCalledWithNonExistingRecipe() throws Exception {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        when(recipeService.updateRecipe(any(Integer.class), any(RecipeDto.class)))
                .thenThrow(new ResourceNotFoundException("Recipe not found"));

        mockMvc.perform(MockMvcRequestBuilders.put("/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(recipeDto)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorMessage").value("Recipe not found"));
    }


    @Test
    void shouldReturnOkStatusAndUpdatedRecipe_whenUpdateRecipeIsCalledWithValidIdAndRecipeDto() throws Exception {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        when(recipeService.updateRecipe(any(Integer.class), any(RecipeDto.class))).thenReturn(recipeDto);

        mockMvc.perform(MockMvcRequestBuilders.put("/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(recipeDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(recipeDto.getName()))
                .andExpect(jsonPath("$.description").value(recipeDto.getDescription()));
    }

    @Test
    void shouldReturnBadRequestStatus_whenUpdateRecipeIsCalledWithInvalidData() throws Exception {
        RecipeDto invalidRecipeDto = GetTestObjects.getInvalidRecipeDto();

        mockMvc.perform(MockMvcRequestBuilders.put("/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRecipeDto)))
                .andExpect(status().isBadRequest());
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
                .andExpect(content().json(objectMapper.writeValueAsString(recipeDto)));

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
    }


    @Test
    void shouldReturnRecipe_whenGetRecipeByIdIsCalled() throws Exception {

        int id = 1;
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeService.getRecipeById(id)).thenReturn(recipeDto);

        mockMvc.perform(get("/recipes/id?id={id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(recipeDto.getName()))
                .andExpect(jsonPath("$.description").value(recipeDto.getDescription()))
                .andExpect(jsonPath("$.category").value(recipeDto.getCategory()))
                .andExpect(jsonPath("$.preparationTime").value(recipeDto.getPreparationTime()));
    }
    @Test
    void shouldReturnRecipesByTag_whenGetRecipesByTagIsCalled() throws Exception {

        String tag = "Test";
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        List<RecipeDto> recipeDtos = Arrays.asList(recipeDto, recipeDto);

        when(recipeService.getRecipesByTag(tag)).thenReturn(recipeDtos);

        mockMvc.perform(get("/recipes/tag?tag={tag}", tag))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name").value(recipeDto.getName()))
                .andExpect(jsonPath("$[0].description").value(recipeDto.getDescription()))
                .andExpect(jsonPath("$[0].category").value(recipeDto.getCategory()))
                .andExpect(jsonPath("$[0].preparationTime").value(recipeDto.getPreparationTime()));
    }


    @Test
    void shouldReturnEmptyList_whenNoRecipesFoundByTag() throws Exception {

        String tag = "Test";
        List<RecipeDto> recipeDtos = Collections.emptyList();

        when(recipeService.getRecipesByTag(tag)).thenReturn(recipeDtos);

        mockMvc.perform(get("/recipes/tag?tag={tag}", tag))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }


    @Test
    public void shouldDeleteByRecipeId() throws Exception {
        Integer recipeId = 1;
        mockMvc.perform(delete("/recipes")
                        .param("recipeId", recipeId.toString())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string(RecipeConstants.RECIPE_DELETED_SUCCESS));

        verify(recipeService).deleteRecipeById(recipeId);
    }
    @Test

    public void shouldDeleteByCategory() throws Exception {
        String category = "Dessert";
        mockMvc.perform(delete("/recipes")
                        .param("category", category)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string(String.format(RecipeConstants.RECIPES_DELETED_BY_CATEGORY, category)));

        verify(recipeService).deleteRecipesByCategory(category);
    }
    @Test

    public void shouldThrowExceptionWhenNoParameterProvided() throws Exception {
        mockMvc.perform(delete("/recipes")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(RecipeConstants.RECIPE_OR_CATEGORY_REQUIRED));
    }
}
