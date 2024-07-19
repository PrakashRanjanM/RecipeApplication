package com.epam.recipe_service.service;

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.dto.RecipeResponse;
import com.epam.recipe_service.entity.RecipeEntity;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class RecipeServiceImpl implements RecipeService{


    private final RecipeRepository recipeRepository;
    private final ObjectMapper objectMapper;

    public RecipeServiceImpl(RecipeRepository recipeRepository, ObjectMapper objectMapper) {
        this.recipeRepository = recipeRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public RecipeResponse updateRecipe(Integer id, RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException {
        RecipeEntity existingRecipe = recipeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recipe: " + recipeDto.getName() + " does not exist."));
        objectMapper.updateValue(existingRecipe, recipeDto);
        RecipeEntity updatedRecipe = recipeRepository.save(existingRecipe);
        RecipeDto updatedRecipeDto = objectMapper.convertValue(updatedRecipe, RecipeDto.class);
        return new RecipeResponse("Recipe: " + recipeDto.getName() + " was updated Successfully!!", updatedRecipeDto);
    }
}

