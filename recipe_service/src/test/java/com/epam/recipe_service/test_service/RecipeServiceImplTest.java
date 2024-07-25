package com.epam.recipe_service.test_service;

<<<<<<< HEAD
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
=======
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.epam.recipe_service.service.RecipeServiceImpl;
import com.epam.recipe_service.util.GetTestObjects;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
>>>>>>> 0a57f52 (refactoring of test cases)

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.epam.recipe_service.service.RecipeServiceImpl;
import com.epam.recipe_service.util.GetTestObjects;
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

<<<<<<< HEAD
=======
import static org.junit.jupiter.api.Assertions.*;
<<<<<<< HEAD
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
>>>>>>> 0a57f52 (refactoring of test cases)
=======
>>>>>>> 4e05a88 (did some refactoring)
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class RecipeServiceImplTest {

    @Mock
    private RecipeRepository recipeRepository;

    @Mock
    private ObjectMapper objectMapper;
<<<<<<< HEAD

    @InjectMocks
    private RecipeServiceImpl recipeService;


    @Test
    void testGetRecipesByName_EmptyName() {
        when(recipeRepository.findByName("")).thenReturn(Collections.emptyList());
        assertThrows(ResourceNotFoundException.class, () -> recipeService.getRecipesByName(""));
    }

    @Test
    void testGetRecipesByName() throws ResourceNotFoundException {
        String name = "Pasta";
        Recipe recipeEntity = GetTestObjects.getRecipe();
        recipeEntity.setName(name);
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        recipeDto.setName(name);

        List<Recipe> recipeEntities = Collections.singletonList(recipeEntity);
        when(recipeRepository.findByName(name)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipeEntity, RecipeDto.class)).thenReturn(recipeDto);

        List<RecipeDto> result = recipeService.getRecipesByName(name);

        verify(recipeRepository, times(1)).findByName(name);
        verify(objectMapper, times(1)).convertValue(recipeEntity, RecipeDto.class);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(name, result.get(0).getName());
    }

    @Test
    void shouldReturnUpdatedRecipe_whenUpdateRecipeIsCalled() throws Exception {
        Recipe recipe = GetTestObjects.getRecipe();
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeRepository.findById(1)).thenReturn(Optional.of(recipe));
        when(objectMapper.updateValue(recipe, recipeDto)).thenReturn(recipe);
        when(recipeRepository.save(any(Recipe.class))).thenReturn(recipe);
        when(objectMapper.convertValue(recipe, RecipeDto.class)).thenReturn(recipeDto);

        RecipeDto result = recipeService.updateRecipe(1, recipeDto);

        assertEquals(recipeDto, result);
        verify(recipeRepository, times(1)).findById(1);
        verify(recipeRepository, times(1)).save(any(Recipe.class));
    }

    @Test
    void shouldThrowResourceNotFoundException_whenUpdateRecipeIsCalledWithNonExistingRecipe() {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> recipeService.updateRecipe(1, recipeDto));
    }
    @Test
    void testGetRecipesByName_NotFound() {
        String name = "NonExistentRecipe";
        when(recipeRepository.findByName(name)).thenReturn(Collections.emptyList());
        assertThrows(ResourceNotFoundException.class, () -> recipeService.getRecipesByName(name));
    }

    @Test
    void testGetRecipesByName_ConversionError() {
        String name = "Pasta";
        Recipe recipe = GetTestObjects.getRecipe();
        recipe.setName(name);

        List<Recipe> recipeEntities = Collections.singletonList(recipe);
        when(recipeRepository.findByName(name)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipe, RecipeDto.class))
                .thenThrow(new RuntimeException("Error converting RecipeEntity to RecipeDto"));

        assertThrows(RuntimeException.class, () -> recipeService.getRecipesByName(name));
    }

    @Test
    void testGetRecipesByName_NullName() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> recipeService.getRecipesByName(null));
        assertEquals("Recipe name must not be null", exception.getMessage());
    }

    @Test
    void testGetRecipesByPreparationTime() throws ResourceNotFoundException {
        int prepTime = 30;
        Recipe recipe = GetTestObjects.getRecipe();
        recipe.setPreparationTime(prepTime);
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        recipeDto.setPreparationTime(prepTime);

        List<Recipe> recipeEntities = Collections.singletonList(recipe);
        when(recipeRepository.findByPreparationTime(prepTime)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipe, RecipeDto.class)).thenReturn(recipeDto);

        List<RecipeDto> result = recipeService.getRecipesByPreparationTime(prepTime);

        verify(recipeRepository, times(1)).findByPreparationTime(prepTime);
        verify(objectMapper, times(1)).convertValue(recipe, RecipeDto.class);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(prepTime, result.get(0).getPreparationTime());
    }
     @Test
    void shouldThrowJsonMappingException_whenUpdateRecipeIsCalledWithInvalidData() throws JsonMappingException {
        Recipe recipe = GetTestObjects.getRecipe();
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeRepository.findById(1)).thenReturn(Optional.of(recipe));
        when(objectMapper.updateValue(recipe, recipeDto)).thenThrow(JsonMappingException.class);

        assertThrows(JsonMappingException.class, () -> recipeService.updateRecipe(1, recipeDto));
    }

    @Test
    void testGetRecipesByPreparationTime_NotFound() {
        int prepTime = 45;
        when(recipeRepository.findByPreparationTime(prepTime)).thenReturn(Collections.emptyList());
        assertThrows(ResourceNotFoundException.class, () -> recipeService.getRecipesByPreparationTime(prepTime));
    }

    @Test
    void testGetRecipesByPreparationTime_ConversionError() {
        int prepTime = 30;
        Recipe recipeEntity = GetTestObjects.getRecipe();
        recipeEntity.setPreparationTime(prepTime);

        List<Recipe> recipeEntities = Collections.singletonList(recipeEntity);
        when(recipeRepository.findByPreparationTime(prepTime)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipeEntity, RecipeDto.class))
                .thenThrow(new RuntimeException("Failed to convert RecipeEntity to RecipeDto"));

        assertThrows(RuntimeException.class, () -> recipeService.getRecipesByPreparationTime(prepTime));
    }


    @Test
    void testGetRecipesByPreparationTime_MultipleRecipes() throws ResourceNotFoundException {
        int prepTime = 30;

        Recipe recipeEntity1 = GetTestObjects.getRecipe();
        recipeEntity1.setId(1);
        recipeEntity1.setName("Recipe 1");
        recipeEntity1.setPreparationTime(prepTime);

        Recipe recipeEntity2 = GetTestObjects.getRecipe();
        recipeEntity2.setId(2);
        recipeEntity2.setName("Recipe 2");
        recipeEntity2.setPreparationTime(prepTime);

        List<Recipe> recipeEntities = Arrays.asList(recipeEntity1, recipeEntity2);

        RecipeDto recipeDto1 = GetTestObjects.getRecipeDto();
        recipeDto1.setId(1);
        recipeDto1.setName("Recipe 1");
        recipeDto1.setPreparationTime(prepTime);

        RecipeDto recipeDto2 = GetTestObjects.getRecipeDto();
        recipeDto2.setId(2);
        recipeDto2.setName("Recipe 2");
        recipeDto2.setPreparationTime(prepTime);

        when(recipeRepository.findByPreparationTime(prepTime)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipeEntity1, RecipeDto.class)).thenReturn(recipeDto1);
        when(objectMapper.convertValue(recipeEntity2, RecipeDto.class)).thenReturn(recipeDto2);

        List<RecipeDto> results = recipeService.getRecipesByPreparationTime(prepTime);

        verify(recipeRepository, times(1)).findByPreparationTime(prepTime);
        verify(objectMapper, times(2)).convertValue(any(Recipe.class), eq(RecipeDto.class));

        assertNotNull(results);
        assertEquals(2, results.size());
        assertEquals(recipeDto1, results.get(0));
        assertEquals(recipeDto2, results.get(1));
    }


    @Test
    void testGetRecipesByPreparationTime_NegativeOrZeroTime() {

        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        IllegalArgumentException exception1 = assertThrows(IllegalArgumentException.class, () -> recipeService.getRecipesByPreparationTime(-10));
        assertEquals("Preparation time must be greater than zero", exception1.getMessage());

        IllegalArgumentException exception2 = assertThrows(IllegalArgumentException.class, () -> recipeService.getRecipesByPreparationTime(0));
        assertEquals("Preparation time must be greater than zero", exception2.getMessage());
        assertThrows(ResourceNotFoundException.class, () -> recipeService.updateRecipe(1, recipeDto));
    }

    @Test
    void shouldCheckIf_EntitySavedSuccessfully() {

        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        Recipe recipeEntity = GetTestObjects.getRecipe();

        Mockito.when(recipeRepository.save(Mockito.any())).thenReturn(recipeEntity);

        recipeService.createRecipe(recipeDto);

        Mockito.verify(recipeRepository, Mockito.times(1)).save(Mockito.any());

    }

    @Test
    void shouldReturnAllRecipes_whenGetAllRecipesIsCalled() throws ResourceNotFoundException {
        List<Recipe> expectedRecipes = Arrays.asList(GetTestObjects.getRecipe(), GetTestObjects.getRecipe());
        when(recipeRepository.findAll()).thenReturn(expectedRecipes);
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        List<RecipeDto> actualRecipes = recipeService.getAllRecipes();

        assertEquals(2, actualRecipes.size());
    }
=======
>>>>>>> 0a57f52 (refactoring of test cases)

    @Test
    void shouldReturnAllRecipes() throws ResourceNotFoundException {
        List<Recipe> expectedRecipes = Arrays.asList(GetTestObjects.getRecipeEntity(), GetTestObjects.getRecipeEntity());
        when(recipeRepository.findAll()).thenReturn(expectedRecipes);
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        when(objectMapper.convertValue(GetTestObjects.getRecipeEntity(), RecipeDto.class)).thenReturn(recipeDto);

        List<RecipeDto> actualRecipes = recipeService.getAllRecipes();

        assertEquals(2, actualRecipes.size());
    }

    @Test
    void shouldThrowExceptionWhenNoRecipesFound() {
        when(recipeRepository.findAll()).thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class, () -> recipeService.getAllRecipes());
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
    void shouldReturnRecipes_whenGetRecipesByCategoryIsCalledWithExistingCategory() throws ResourceNotFoundException {
        String category = "Test";
        List<Recipe> expectedRecipes = Arrays.asList(GetTestObjects.getRecipe(), GetTestObjects.getRecipe());
        when(recipeRepository.findByCategory(anyString())).thenReturn(expectedRecipes);
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();


        List<RecipeDto> actualRecipes = recipeService.getRecipesByCategory(category);

        assertEquals(2, actualRecipes.size());
    }

    @Test

    void shouldThrowResourceNotFoundException_whenGetRecipesByCategoryIsCalledWithNoRecipesInCategory() {
=======
    void shouldReturnAllRecipes_whenRecipesExist() throws ResourceNotFoundException {

        Recipe recipeEntity = new Recipe(); // replace with a real RecipeEntity
        List<Recipe> recipeEntities = Collections.singletonList(recipeEntity);
        RecipeDto recipeDto = new RecipeDto(); // replace with a real RecipeDto
        when(recipeRepository.findAll()).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipeEntity, RecipeDto.class)).thenReturn(recipeDto);

        RecipeResponse result = recipeService.getAllRecipes();


        assertEquals("Successfully retrieved 1 recipes.", result.getMessage());
        assertEquals(1, result.getRecipes().size());
        assertEquals(recipeDto, result.getRecipes().get(0));
    }

    @Test
    void shouldReturnUpdatedRecipes_whenGetRecipesByCategoryIsCalled() throws ResourceNotFoundException {
=======
    void shouldReturnRecipesByCategory() throws ResourceNotFoundException {
>>>>>>> 4e05a88 (did some refactoring)
        String category = "Test";
        List<Recipe> expectedRecipes = Arrays.asList(GetTestObjects.getRecipeEntity(), GetTestObjects.getRecipeEntity());
        when(recipeRepository.findByCategory(category)).thenReturn(expectedRecipes);
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        when(objectMapper.convertValue(GetTestObjects.getRecipeEntity(), RecipeDto.class)).thenReturn(recipeDto);

        List<RecipeDto> actualRecipes = recipeService.getRecipesByCategory(category);

        assertEquals(2, actualRecipes.size());
    }

    @Test
    void shouldThrowException_WhenNoRecipesFoundByCategory() {
>>>>>>> 0a57f52 (refactoring of test cases)
        String category = "Test";
        when(recipeRepository.findByCategory(category)).thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class, () -> recipeService.getRecipesByCategory(category));
    }

}