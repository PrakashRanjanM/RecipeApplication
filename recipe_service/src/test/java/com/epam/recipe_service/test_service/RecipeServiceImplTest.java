//package com.epam.recipe_service.test_service;
//
//
//import com.epam.recipe_service.utils.GetTestObjects;
//import com.fasterxml.jackson.databind.JsonMappingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.Mockito.*;
//
//@SpringBootTest
//class RecipeServiceImplTest {
//
//    @InjectMocks
//    private RecipeServiceImpl recipeService;
//
//    @Mock
//    private RecipeRepository recipeRepository;
//
//    @Mock
//    private ObjectMapper objectMapper;
//
//    @Test
//    void shouldReturnUpdatedRecipe_whenUpdateRecipeIsCalled() throws JsonMappingException, RecipeException {
//        RecipeEntity recipeEntity = GetTestObjects.getRecipeEntity();
//        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
//        RecipeResponse expectedResponse = new RecipeResponse("Recipe: " + recipeDto.getName() + " was updated Successfully!!", recipeDto);
//
//        when(recipeRepository.findById(1)).thenReturn(Optional.of(recipeEntity));
//        when(objectMapper.updateValue(recipeEntity, recipeDto)).thenReturn(recipeEntity);
//        when(recipeRepository.save(recipeEntity)).thenReturn(recipeEntity);
//        when(objectMapper.convertValue(recipeEntity, RecipeDto.class)).thenReturn(recipeDto);
//
//        RecipeResponse result = recipeService.updateRecipe(1, recipeDto);
//
//        assertEquals(expectedResponse, result);
//        verify(recipeRepository, times(1)).findById(1);
//        verify(recipeRepository, times(1)).save(recipeEntity);
//    }
//
//    @Test
//    void shouldThrowRecipeException_whenUpdateRecipeIsCalledWithNonExistingRecipe() throws RecipeException{
//        RecipeDto recipeDto = GetTestObjects.getRecipeDto();
//
//        when(recipeRepository.findById(1)).thenReturn(Optional.empty());
//
//        assertThrows(RecipeException.class, () -> recipeService.updateRecipe(1, recipeDto));
//    }
//}
