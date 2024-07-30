package com.epam.recipe_service.service;

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;
import com.epam.recipe_service.handler.RecipeClassExceptionHandle;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;


import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class RecipeServiceImpl implements RecipeService{

    private final ObjectMapper objectMapper;
    private final RecipeRepository recipeRepository;

    public RecipeServiceImpl(RecipeRepository recipeRepository, ObjectMapper objectMapper) {
        this.recipeRepository = recipeRepository;
        this.objectMapper = objectMapper;
    }


    @Override
    public List<RecipeDto> getRecipesByName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Invalid search. The input should not be null.");
        }
        String normalizedName = name.trim().replaceAll("\\s+", " ");
        if (normalizedName.isEmpty()) {
            throw new IllegalArgumentException("Invalid search. The input should not be empty.");
        }
        if (!normalizedName.matches("^[\\p{L}\\d .'-]+$")) {
            throw new IllegalArgumentException("Invalid search. The input should contain only valid characters.");
        }
        List<Recipe> recipeEntities = recipeRepository.findByNameContainingIgnoreCase(normalizedName);
        if (recipeEntities.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found with name: " + normalizedName);
        }
        try {
            return recipeEntities.stream()
                    .map(entity -> objectMapper.convertValue(entity, RecipeDto.class))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Error converting RecipeEntity to RecipeDto", e);
        }
    }

    @Override
    public List<RecipeDto> getRecipesByPreparationTime(int preparationTime) {
        if (preparationTime <= 0) {
            throw new IllegalArgumentException("Preparation time must be greater than zero");
        }

        List<Recipe> recipeEntities = recipeRepository.findWithPreparationTimeLessThanEqual(preparationTime);
        if (recipeEntities.isEmpty()) {
            recipeEntities = recipeRepository.findAll();
        }

        try {
            return recipeEntities.stream()
                    .map(entity -> objectMapper.convertValue(entity, RecipeDto.class))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Error converting RecipeEntity to RecipeDto", e);
        }
    }

    @Override
    public RecipeDto updateRecipe(Integer id, RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException {
        Recipe existingRecipe = recipeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recipe: " + recipeDto.getName() + " does not exist."));
        objectMapper.updateValue(existingRecipe, recipeDto);
        Recipe updatedRecipe = recipeRepository.save(existingRecipe);
        return objectMapper.convertValue(updatedRecipe, RecipeDto.class);
    }

    public RecipeDto createRecipe(RecipeDto recipeDto) {
        Recipe recipeEntity = objectMapper.convertValue(recipeDto, Recipe.class);
        return objectMapper.convertValue(recipeRepository.save(recipeEntity), RecipeDto.class);
    }


    public void deleteRecipeById(Integer recipeId) throws RecipeClassExceptionHandle {
        Optional.ofNullable(recipeId)
                .orElseThrow(() -> new IllegalArgumentException("Id must not be null"));

        Optional.of(recipeId)
                .filter(id -> id > 0)
                .orElseThrow(() -> new IllegalArgumentException("Id must not be zero or negative"));
        recipeRepository.findById(recipeId).orElseThrow(() -> new RecipeClassExceptionHandle("Recipe not found for RecipeId: " + recipeId));
        recipeRepository.deleteById(recipeId);
    }

    @Override
    public List<RecipeDto> getAllRecipes() throws ResourceNotFoundException {
        List<Recipe> recipes = recipeRepository.findAll();
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found");
        }
        return recipes.stream()
                .map(recipe -> objectMapper.convertValue(recipe, RecipeDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<RecipeDto> getRecipesByCategory(String category) throws ResourceNotFoundException{
        List<Recipe> recipes = recipeRepository.findByCategory(category);
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found under category: " + category);
        }
        return recipes.stream()
                .map(recipe -> objectMapper.convertValue(recipe, RecipeDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public RecipeDto getRecipeById(int id) throws ResourceNotFoundException {
        if (id < 0) {
            throw new IllegalArgumentException("Id must be a positive number");
        }
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No recipe found with id: " + id));
        return objectMapper.convertValue(recipe, RecipeDto.class);
    }

    @Override
    public List<RecipeDto> getRecipesByTag(String tag) throws ResourceNotFoundException {
        List<Recipe> recipes = recipeRepository.findByTag(tag);
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found under tag: " + tag);
        }
        return recipes.stream()
                .map(recipe -> objectMapper.convertValue(recipe, RecipeDto.class))
                .collect(Collectors.toList());
    }

}


