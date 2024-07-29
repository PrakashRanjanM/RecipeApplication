package com.epam.recipe_service.test_controller;


import com.epam.recipe_service.config.SecurityConfig;
import com.epam.recipe_service.controller.RecipeController;
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.handler.RecipeClassExceptionHandle;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.CustomUserDetailsService;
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
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


@ExtendWith(SpringExtension.class)
@WebMvcTest(value = RecipeController.class,
        includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
                classes = SecurityConfig.class))
class RecipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RecipeService recipeService;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;


    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser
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
    @WithMockUser
    void getRecipeByName_ShouldReturnNotFound() throws Exception {
        String name = "title";
        when(recipeService.getRecipesByName(name)).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/recipes/name?name={name}", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", Matchers.hasSize(0)));
    }

    @Test
    @WithMockUser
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
    @WithMockUser
    void getRecipeByPreparationTime_ShouldReturnNotFound() throws Exception {
        int time = 10;
        when(recipeService.getRecipesByPreparationTime(time)).thenThrow(new ResourceNotFoundException("Recipe not found"));

        mockMvc.perform(get("/recipes/preparation-time?time={time}", time))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorMessage").value("Recipe not found"))
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND")); // Change here
    }

    @Test
    @WithMockUser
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
    @WithMockUser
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
    @WithMockUser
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
    @WithMockUser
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
    @WithMockUser
    void shouldReturnBadRequestStatus_WithInvalidRecipeDto() throws Exception {

        RecipeDto recipeDto = GetTestObjects.getInvalidRecipeDto();

        mockMvc.perform(MockMvcRequestBuilders
                        .post("/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(recipeDto)))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }


    @Test
    @WithMockUser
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
    @WithMockUser
    void shouldReturnEmptyList_whenNoRecipesFound() throws Exception {

        List<RecipeDto> recipeDtos = Collections.emptyList();

        when(recipeService.getAllRecipes()).thenReturn(recipeDtos);

        mockMvc.perform(get("/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    @WithMockUser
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
    @WithMockUser
    void shouldReturnEmptyList_whenNoRecipesFoundByCategory() throws Exception {

        String category = "Test";
        List<RecipeDto> recipeDtos = Collections.emptyList();

        when(recipeService.getRecipesByCategory(category)).thenReturn(recipeDtos);

        mockMvc.perform(get("/recipes/category?category={category}", category))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }


    @Test
    @WithMockUser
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
    @WithMockUser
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
    @WithMockUser
    void shouldReturnEmptyList_whenNoRecipesFoundByTag() throws Exception {

        String tag = "Test";
        List<RecipeDto> recipeDtos = Collections.emptyList();

        when(recipeService.getRecipesByTag(tag)).thenReturn(recipeDtos);

        mockMvc.perform(get("/recipes/tag?tag={tag}", tag))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }



    void shouldReturnNoContent_whenDeleteRecipeByIdIsCalledWithValidId() throws Exception {

        doNothing().when(recipeService).deleteRecipeById(1);

        mockMvc.perform(MockMvcRequestBuilders
                        .delete("/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.content().string("Recipe successfully deleted"));
    }

    @Test
    void shouldReturnNotFound_whenDeleteRecipeByIdIsCalledWithInvalidId() throws Exception {
        doThrow(new RecipeClassExceptionHandle("Recipe not found for RecipeId: 1")).when(recipeService).deleteRecipeById(1);

        mockMvc.perform(MockMvcRequestBuilders
                        .delete("/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
