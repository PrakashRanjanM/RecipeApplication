package com.epam.recipe_service.test_service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

<<<<<<< recipe_service/src/test/java/com/epam/recipe_service/test_service/RecipeServiceImplTest.java
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.epam.recipe_service.service.RecipeServiceImpl;
import com.epam.recipe_service.util.GetTestObjects;
import org.junit.jupiter.api.BeforeEach;
=======
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.dto.RecipeResponse;
import com.epam.recipe_service.entity.Recipe;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.epam.recipe_service.service.RecipeServiceImpl;
import com.epam.recipe_service.utils.GetTestObjects;
import com.fasterxml.jackson.databind.ObjectMapper;
>>>>>>> recipe_service/src/test/java/com/epam/recipe_service/test_service/RecipeServiceImplTest.java
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.RecipeEntity;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;


class RecipeServiceImplTest {

    @Mock
    private RecipeRepository recipeRepository;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private RecipeServiceImpl recipeService;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetRecipesByName_EmptyName() {
        when(recipeRepository.findByName("")).thenReturn(Collections.emptyList());
        assertThrows(ResourceNotFoundException.class, () -> recipeService.getRecipesByName(""));
    }

    @Test
    void testGetRecipesByName() throws ResourceNotFoundException {
        String name = "Pasta";
        RecipeEntity recipeEntity = GetTestObjects.getRecipeEntity();
        recipeEntity.setName(name);
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        recipeDto.setName(name);

        List<RecipeEntity> recipeEntities = Collections.singletonList(recipeEntity);
        when(recipeRepository.findByName(name)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipeEntity, RecipeDto.class)).thenReturn(recipeDto);

    @Test
    void shouldReturnUpdatedRecipe_whenUpdateRecipeIsCalled() throws Exception {
        Recipe recipe = GetTestObjects.getRecipeEntity();
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        RecipeResponse expectedResponse = new RecipeResponse("Recipe: " + recipeDto.getName() + " was updated Successfully!!", recipeDto);

        when(recipeRepository.findById(1)).thenReturn(Optional.of(recipe));
        when(objectMapper.convertValue(recipe, RecipeDto.class)).thenReturn(recipeDto);
        when(recipeRepository.save(any(Recipe.class))).thenReturn(recipe);

        List<RecipeDto> result = recipeService.getRecipesByName(name);

        verify(recipeRepository, times(1)).findByName(name);
        verify(objectMapper, times(1)).convertValue(recipeEntity, RecipeDto.class);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(name, result.get(0).getName());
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
        RecipeEntity recipeEntity = GetTestObjects.getRecipeEntity();
        recipeEntity.setName(name);

        List<RecipeEntity> recipeEntities = Collections.singletonList(recipeEntity);
        when(recipeRepository.findByName(name)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipeEntity, RecipeDto.class))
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
        RecipeEntity recipeEntity = GetTestObjects.getRecipeEntity();
        recipeEntity.setPreparationTime(prepTime);
=======
        assertEquals(expectedResponse, result);
        verify(recipeRepository, times(1)).findById(1);
        verify(recipeRepository, times(1)).save(any(Recipe.class));
    }

    @Test
    void shouldThrowRecipeException_whenUpdateRecipeIsCalledWithNonExistingRecipe() {
        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
        recipeDto.setPreparationTime(prepTime);

        List<RecipeEntity> recipeEntities = Collections.singletonList(recipeEntity);
        when(recipeRepository.findByPreparationTime(prepTime)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipeEntity, RecipeDto.class)).thenReturn(recipeDto);

        List<RecipeDto> result = recipeService.getRecipesByPreparationTime(prepTime);

        verify(recipeRepository, times(1)).findByPreparationTime(prepTime);
        verify(objectMapper, times(1)).convertValue(recipeEntity, RecipeDto.class);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(prepTime, result.get(0).getPreparationTime());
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
        RecipeEntity recipeEntity = GetTestObjects.getRecipeEntity();
        recipeEntity.setPreparationTime(prepTime);

        List<RecipeEntity> recipeEntities = Collections.singletonList(recipeEntity);
        when(recipeRepository.findByPreparationTime(prepTime)).thenReturn(recipeEntities);
        when(objectMapper.convertValue(recipeEntity, RecipeDto.class))
                .thenThrow(new RuntimeException("Failed to convert RecipeEntity to RecipeDto"));

        assertThrows(RuntimeException.class, () -> recipeService.getRecipesByPreparationTime(prepTime));
    }

    @Test
    void testGetRecipesByPreparationTime_NegativeTime() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> recipeService.getRecipesByPreparationTime(-10));
        assertEquals("Preparation time must be greater than zero", exception.getMessage());
    }

    @Test
    void testGetRecipesByPreparationTime_ZeroTime() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> recipeService.getRecipesByPreparationTime(0));
        assertEquals("Preparation time must be greater than zero", exception.getMessage());
    }

    @Test
    void testGetRecipesByPreparationTime_MultipleRecipes() throws ResourceNotFoundException {
        int prepTime = 30;

        RecipeEntity recipeEntity1 = GetTestObjects.getRecipeEntity();
        recipeEntity1.setId(1);
        recipeEntity1.setName("Recipe 1");
        recipeEntity1.setPreparationTime(prepTime);

        RecipeEntity recipeEntity2 = GetTestObjects.getRecipeEntity();
        recipeEntity2.setId(2);
        recipeEntity2.setName("Recipe 2");
        recipeEntity2.setPreparationTime(prepTime);

        List<RecipeEntity> recipeEntities = Arrays.asList(recipeEntity1, recipeEntity2);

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
        verify(objectMapper, times(2)).convertValue(any(RecipeEntity.class), eq(RecipeDto.class));

        assertNotNull(results);
        assertEquals(2, results.size());
        assertEquals(recipeDto1, results.get(0));
        assertEquals(recipeDto2, results.get(1));
    }


    @Test
    void testGetRecipesByPreparationTime_NegativeOrZeroTime() {
        IllegalArgumentException exception1 = assertThrows(IllegalArgumentException.class, () -> recipeService.getRecipesByPreparationTime(-10));
        assertEquals("Preparation time must be greater than zero", exception1.getMessage());

        IllegalArgumentException exception2 = assertThrows(IllegalArgumentException.class, () -> recipeService.getRecipesByPreparationTime(0));
        assertEquals("Preparation time must be greater than zero", exception2.getMessage());
=======
        assertThrows(ResourceNotFoundException.class, () -> recipeService.updateRecipe(1, recipeDto));
>>>>>>> recipe_service/src/test/java/com/epam/recipe_service/test_service/RecipeServiceImplTest.java
    }
}
