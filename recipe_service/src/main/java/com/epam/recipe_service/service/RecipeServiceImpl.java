//package com.epam.recipe_service.service;
//
//import com.epam.recipe_service.handler.RecipeException;
//import com.epam.recipe_service.repository.RecipeRepository;
//import com.fasterxml.jackson.databind.JsonMappingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.springframework.stereotype.Service;
//
//@Service
//public class RecipeServiceImpl implements RecipeService{
//
//
//    private final RecipeRepository recipeRepository;
//    private final ObjectMapper objectMapper;
//
//    public RecipeServiceImpl(RecipeRepository recipeRepository, ObjectMapper objectMapper) {
//        this.recipeRepository = recipeRepository;
//        this.objectMapper = objectMapper;
//    }
//
//    @Override
//    public RecipeResponse updateRecipe(Integer id, RecipeDto recipeDto) throws JsonMappingException, RecipeException {
//        RecipeEntity existingRecipe = recipeRepository.findById(id).orElseThrow(() -> new RecipeException("Recipe: " + recipeDto.getName() + " does not exist."));
//        objectMapper.updateValue(existingRecipe, recipeDto);
//        RecipeEntity updatedRecipe = recipeRepository.save(existingRecipe);
//        RecipeDto updatedRecipeDto = objectMapper.convertValue(updatedRecipe, RecipeDto.class);
//        return new RecipeResponse("Recipe: " + recipeDto.getName() + " was updated Successfully!!", updatedRecipeDto);
//    }
//}
//
