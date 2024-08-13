package com.epam.recipe_service.test_service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.epam.recipe_service.constants.RecipeConstants;
import com.epam.recipe_service.handler.RecipeClassExceptionHandle;
import com.epam.recipe_service.service.RecipeServiceImpl;
import com.epam.recipe_service.util.GetTestObjects;
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.concurrent.atomic.AtomicInteger;

import com.fasterxml.jackson.databind.JsonMappingException;
import org.mockito.Mockito;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class RecipeServiceImplTest {

    @Mock
    private RecipeRepository recipeRepository;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private RecipeServiceImpl recipeService;

    @Test
    void testGetRecipesByName_EmptyName() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                recipeService.getRecipesByName(""));
        assertEquals("Invalid search. The input should not be empty.",
                exception.getMessage());
    }

    @Test
    void testGetRecipesByName() {
        String partialName = "Pasta";
        Recipe recipe = GetTestObjects.getRecipe();
        recipe.setName(partialName);
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        recipeDto.setName(partialName);

        List<Recipe> recipeEntities = Collections.singletonList(recipe);
        when(recipeRepository.findByNameContainingIgnoreCase(partialName)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipe, RecipeDto.class)).thenReturn(recipeDto);

        List<RecipeDto> result = recipeService.getRecipesByName(partialName);

        verify(recipeRepository, times(1)).findByNameContainingIgnoreCase(partialName);
        verify(objectMapper, times(1)).convertValue(recipe, RecipeDto.class);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(partialName, result.get(0).getName());
    }

    @Test
    void shouldThrowResourceNotFoundException_whenUpdateRecipeIsCalledWithNonExistingRecipe() {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> recipeService.updateRecipe(1, recipeDto));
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
    void testGetRecipesByName_NotFound() {
        String name = "NonExistentRecipe";
        when(recipeRepository.findByNameContainingIgnoreCase(name)).thenReturn(Collections.emptyList());
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () ->
                recipeService.getRecipesByName(name));
        assertEquals("No recipes found with name: " + name, exception.getMessage());
    }

    @Test
    void testGetRecipesByName_ConversionError() {
        String name = "Pasta";
        Recipe recipe = GetTestObjects.getRecipe();
        recipe.setName(name);

        List<Recipe> recipeEntities = Collections.singletonList(recipe);
        when(recipeRepository.findByNameContainingIgnoreCase(name)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(any(Recipe.class), eq(RecipeDto.class)))
                .thenThrow(new RuntimeException("Error converting RecipeEntity to RecipeDto"));

        assertThrows(RuntimeException.class, () -> recipeService.getRecipesByName(name));
    }


    @Test
    void testGetRecipesByName_NullName() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                recipeService.getRecipesByName(null));
        assertEquals("Invalid search. The input should not be null.",
                exception.getMessage());
    }

    @Test
    void testGetRecipesByPreparationTime() throws ResourceNotFoundException {
        int prepTime = 30;
        Recipe recipe = GetTestObjects.getRecipe();
        recipe.setPreparationTime(prepTime);
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        recipeDto.setPreparationTime(prepTime);
        List<Recipe> recipeAllEntities = Collections.singletonList(recipe);

        when(recipeRepository.findWithPreparationTimeLessThanEqual(prepTime)).thenReturn(Collections.emptyList());
        when(recipeRepository.findAll()).thenReturn(recipeAllEntities);
        when(objectMapper.convertValue(recipe, RecipeDto.class)).thenReturn(recipeDto);

        List<RecipeDto> result = recipeService.getRecipesByPreparationTime(prepTime);

        verify(recipeRepository, times(1)).findWithPreparationTimeLessThanEqual(prepTime);
        verify(recipeRepository, times(1)).findAll();
        verify(objectMapper, times(recipeAllEntities.size())).convertValue(any(Recipe.class), eq(RecipeDto.class));

        assertNotNull(result);
        assertEquals(recipeAllEntities.size(), result.size());
        assertEquals(recipeDto.getPreparationTime(), result.get(0).getPreparationTime());
    }


    @Test
    void shouldHandleDataIntegrityIssues_whenUpdateRecipeIsCalled() throws JsonMappingException {
        Recipe recipe = GetTestObjects.getRecipe();
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();

        when(recipeRepository.findById(1)).thenReturn(Optional.of(recipe));
        when(objectMapper.updateValue(recipe, recipeDto)).thenReturn(recipe);
        when(recipeRepository.save(any(Recipe.class))).thenThrow(DataIntegrityViolationException.class);

        assertThrows(DataIntegrityViolationException.class, () -> recipeService.updateRecipe(1, recipeDto));
    }

    @Test
    void testGetRecipesByPreparationTime_NotFound() {
        int prepTime = 45;
        when(recipeRepository.findWithPreparationTimeLessThanEqual(prepTime)).thenReturn(Collections.emptyList());
        when(recipeRepository.findAll()).thenReturn(Collections.emptyList());

        List<RecipeDto> result = recipeService.getRecipesByPreparationTime(prepTime);

        verify(recipeRepository, times(1)).findWithPreparationTimeLessThanEqual(prepTime);
        verify(recipeRepository, times(1)).findAll();

        assertTrue(result.isEmpty());
    }


    @Test
    void testGetRecipesByPreparationTime_ConversionError() {
        int prepTime = 30;
        Recipe recipe = GetTestObjects.getRecipe();
        recipe.setPreparationTime(prepTime);
        List<Recipe> recipeEntities = Arrays.asList(recipe, recipe);  // 2 entities now

        // Only mock findWithPreparationTimeLessThanEqual() because findAll() is not used
        when(recipeRepository.findWithPreparationTimeLessThanEqual(prepTime)).thenReturn(recipeEntities);

        AtomicInteger counter = new AtomicInteger();
        when(objectMapper.convertValue(any(Recipe.class), eq(RecipeDto.class)))
                .thenAnswer(invocation -> {
                    if (counter.getAndIncrement() == 1) {
                        throw new RuntimeException("Failed to convert RecipeEntity to RecipeDto");
                    }
                    return null;
                });

        assertThrows(RuntimeException.class, () -> recipeService.getRecipesByPreparationTime(prepTime));
    }


    @Test
    void testGetRecipesByPreparationTime_MultipleRecipes() throws ResourceNotFoundException {
        int prepTime = 30;
        Recipe recipe1 = GetTestObjects.getRecipe();
        recipe1.setId(1);
        recipe1.setName("Recipe 1");
        recipe1.setPreparationTime(prepTime);

        Recipe recipe2 = GetTestObjects.getRecipe();
        recipe2.setId(2);
        recipe2.setName("Recipe 2");
        recipe2.setPreparationTime(prepTime);

        List<Recipe> recipeEntities = Arrays.asList(recipe1, recipe2);

        RecipeDto recipeDto1 = GetTestObjects.getRecipeDto();
        recipeDto1.setId(1);
        recipeDto1.setName("Recipe 1");
        recipeDto1.setPreparationTime(prepTime);

        RecipeDto recipeDto2 = GetTestObjects.getRecipeDto();
        recipeDto2.setId(2);
        recipeDto2.setName("Recipe 2");
        recipeDto2.setPreparationTime(prepTime);

        when(recipeRepository.findWithPreparationTimeLessThanEqual(prepTime)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipe1, RecipeDto.class)).thenReturn(recipeDto1);
        when(objectMapper.convertValue(recipe2, RecipeDto.class)).thenReturn(recipeDto2);

        List<RecipeDto> results = recipeService.getRecipesByPreparationTime(prepTime);

        verify(recipeRepository, times(1)).findWithPreparationTimeLessThanEqual(prepTime);
        verify(objectMapper, times(recipeEntities.size())).convertValue(any(Recipe.class), eq(RecipeDto.class));

        assertNotNull(results);
        assertEquals(recipeEntities.size(), results.size());
        assertEquals(recipeDto1, results.get(0));
        assertEquals(recipeDto2, results.get(1));
    }


    @Test
    void testGetRecipesByPreparationTime_NegativeOrZeroTime() {
        IllegalArgumentException exception1 = assertThrows(IllegalArgumentException.class, () -> recipeService.getRecipesByPreparationTime(-10));
        assertEquals("Preparation time must be greater than zero", exception1.getMessage());

        IllegalArgumentException exception2 = assertThrows(IllegalArgumentException.class, () -> recipeService.getRecipesByPreparationTime(0));
        assertEquals("Preparation time must be greater than zero", exception2.getMessage());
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

        List<RecipeDto> actualRecipes = recipeService.getAllRecipes();

        assertEquals(2, actualRecipes.size());
    }

    @Test
    void shouldReturnRecipes_whenGetRecipesByCategoryIsCalledWithExistingCategory() throws ResourceNotFoundException {
        String category = "Test";
        List<Recipe> expectedRecipes = Arrays.asList(GetTestObjects.getRecipe(), GetTestObjects.getRecipe());
        when(recipeRepository.findByCategory(anyString())).thenReturn(expectedRecipes);


        List<RecipeDto> actualRecipes = recipeService.getRecipesByCategory(category);

        assertEquals(2, actualRecipes.size());
    }

    @Test
    void shouldThrowException_WhenNoRecipesFoundByCategory() {
        String category = "Test";
        when(recipeRepository.findByCategory(category)).thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class, () -> recipeService.getRecipesByCategory(category));
    }

    @Test
    void shouldThrowException_WhenNoRecipesFound() {
        when(recipeRepository.findAll()).thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class, () -> recipeService.getAllRecipes());
    }


    @Test
    void shouldReturnRecipe_whenGetRecipeByIdIsCalled() throws ResourceNotFoundException {

        int id = 1;
        Recipe recipe = GetTestObjects.getRecipe();
        RecipeDto expectedRecipeDto = GetTestObjects.getRecipeDto();

        when(recipeRepository.findById(id)).thenReturn(Optional.of(recipe));
        when(objectMapper.convertValue(recipe, RecipeDto.class)).thenReturn(expectedRecipeDto);

        RecipeDto actualRecipeDto = recipeService.getRecipeById(id);

        assertEquals(expectedRecipeDto, actualRecipeDto);
    }

    @Test
    void shouldThrowException_whenNoRecipeFoundById() {

        int id = 1;
        when(recipeRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> recipeService.getRecipeById(id));
    }

    @Test
    void shouldThrowException_WhenIdIsNegative() {
        int id = -1;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> recipeService.getRecipeById(id));

        assertEquals("Id must be a positive number", exception.getMessage());
    }

    @Test
    void shouldReturnRecipesByTag_whenGetRecipeByTagIsCalled() throws ResourceNotFoundException {
        String tag = "Test";
        Recipe recipe = GetTestObjects.getRecipe();
        List<Recipe> expectedRecipes = Arrays.asList(recipe, recipe);
        when(recipeRepository.findByTag(tag)).thenReturn(expectedRecipes);
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        when(objectMapper.convertValue(recipe, RecipeDto.class)).thenReturn(recipeDto);

        List<RecipeDto> actualRecipes = recipeService.getRecipesByTag(tag);

        assertEquals(2, actualRecipes.size());
    }

    @Test
    void shouldThrowException_WhenNoRecipesFoundByTag() {
        String tag = "Test";
        when(recipeRepository.findByTag(tag)).thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class, () -> recipeService.getRecipesByTag(tag));
    }
    @Test
    void testDeleteRecipeById_Success() {
        Integer recipeId = GetTestObjects.getValidRecipeId();
        Recipe recipe = GetTestObjects.getSampleRecipe();
        when(recipeRepository.findById(recipeId)).thenReturn(Optional.of(recipe));

        recipeService.deleteRecipeById(recipeId);

        verify(recipeRepository).deleteById(recipeId);
    }

    @Test
    void testDeleteRecipeById_InvalidId() {
        Integer recipeId = GetTestObjects.getValidRecipeId();
        when(recipeRepository.findById(recipeId)).thenReturn(Optional.empty());

        RecipeClassExceptionHandle exception = assertThrows(RecipeClassExceptionHandle.class, () -> recipeService.deleteRecipeById(recipeId));
        assertEquals(RecipeConstants.RECIPE_NOT_FOUND_FOR_ID + recipeId, exception.getMessage());
    }

    @Test
    void testDeleteRecipeById_NullId() {
        Integer recipeId = GetTestObjects.getNullRecipeId();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> recipeService.deleteRecipeById(recipeId));
        assertEquals(RecipeConstants.ID_MUST_NOT_BE_NULL, exception.getMessage());
    }

    @Test
    void testDeleteRecipeById_NegativeId() {
        Integer recipeId = GetTestObjects.getInvalidRecipeId();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> recipeService.deleteRecipeById(recipeId));
        assertEquals(RecipeConstants.ID_MUST_NOT_BE_ZERO_OR_NEGATIVE, exception.getMessage());
    }

    @Test
    void testDeleteRecipeById_ZeroId() {
        Integer recipeId = GetTestObjects.getZeroRecipeId();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> recipeService.deleteRecipeById(recipeId));
        assertEquals(RecipeConstants.ID_MUST_NOT_BE_ZERO_OR_NEGATIVE, exception.getMessage());
    }

    @Test
    void testDeleteRecipesByCategory_Success() {
        String category = GetTestObjects.getValidCategory();
        List<Recipe> recipes = GetTestObjects.getSampleRecipesList();
        when(recipeRepository.findByCategory(category)).thenReturn(recipes);

        assertDoesNotThrow(() -> recipeService.deleteRecipesByCategory(category));
        verify(recipeRepository).deleteAll(recipes);
    }

    @Test
    void testDeleteRecipesByCategory_NullCategory() {
        String category = GetTestObjects.getNullCategory();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> recipeService.deleteRecipesByCategory(category));
        assertEquals(RecipeConstants.INVALID_CATEGORY_NULL, exception.getMessage());
    }

    @Test
    void testDeleteRecipesByCategory_EmptyCategory() {
        String category = GetTestObjects.getEmptyCategory();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> recipeService.deleteRecipesByCategory(category));
        assertEquals(RecipeConstants.INVALID_CATEGORY_EMPTY, exception.getMessage());
    }

    @Test
    void testDeleteRecipesByCategory_InvalidCharacters() {
        String category = GetTestObjects.getInvalidCharactersCategory();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> recipeService.deleteRecipesByCategory(category));
        assertEquals(RecipeConstants.INVALID_CATEGORY_CHARACTERS, exception.getMessage());
    }

    @Test
    void testDeleteRecipesByCategory_NoRecipesFound() {
        String category = GetTestObjects.getNoRecipesFoundCategory();
        when(recipeRepository.findByCategory(category)).thenReturn(Collections.emptyList());
        Exception exception = assertThrows(ResourceNotFoundException.class, () -> recipeService.deleteRecipesByCategory(category));
        assertEquals(String.format(RecipeConstants.NO_RECIPES_FOUND_UNDER_CATEGORY, category), exception.getMessage());
    }


}