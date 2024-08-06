package com.epam.recipe_service.service;

import com.epam.recipe_service.constants.RecipeConstants;
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;
import com.epam.recipe_service.handler.RecipeClassExceptionHandle;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;


import org.springframework.stereotype.Service;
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
            throw new IllegalArgumentException(RecipeConstants.INVALID_SEARCH_NULL);
        }
        String normalizedName = name.trim().replaceAll("\\s+", " ");
        if (normalizedName.isEmpty()) {
            throw new IllegalArgumentException(RecipeConstants.INVALID_SEARCH_EMPTY);
        }
        if (!normalizedName.matches("^[\\p{L}\\d .'-]+$")) {
            throw new IllegalArgumentException(RecipeConstants.INVALID_SEARCH_CHARACTERS);
        }
        List<Recipe> recipeEntities = recipeRepository.findByNameContainingIgnoreCase(normalizedName);
        if (recipeEntities.isEmpty()) {
            throw new ResourceNotFoundException(RecipeConstants.NO_RECIPES_FOUND_WITH_NAME + normalizedName);
        }
        try {
            return recipeEntities.stream()
                    .map(entity -> objectMapper.convertValue(entity, RecipeDto.class))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException(RecipeConstants.ERROR_CONVERSION_ENTITY_TO_DTO, e);
        }
    }


    @Override
    public List<RecipeDto> getRecipesByPreparationTime(int preparationTime) {
        if (preparationTime <= 0) {
            throw new IllegalArgumentException(RecipeConstants.PREPARATION_TIME_ERROR);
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
            throw new RuntimeException(RecipeConstants.ERROR_CONVERSION_ENTITY_TO_DTO, e);
        }
    }

    @Override
    public RecipeDto updateRecipe(Integer id, RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException {
        Recipe existingRecipe = recipeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(RecipeConstants.RECIPE_NOT_EXIST, recipeDto.getName())));
        objectMapper.updateValue(existingRecipe, recipeDto);
        Recipe updatedRecipe = recipeRepository.save(existingRecipe);
        return objectMapper.convertValue(updatedRecipe, RecipeDto.class);
    }

    public RecipeDto createRecipe(RecipeDto recipeDto) {
        Recipe recipeEntity = objectMapper.convertValue(recipeDto, Recipe.class);
        return objectMapper.convertValue(recipeRepository.save(recipeEntity), RecipeDto.class);
    }

    @Override
    public void deleteRecipeById(Integer recipeId) throws RecipeClassExceptionHandle {

        Optional.ofNullable(recipeId)
                .orElseThrow(() -> new IllegalArgumentException(RecipeConstants.ID_MUST_NOT_BE_NULL));

        Optional.of(recipeId)
                .filter(id -> id > 0)
                .orElseThrow(() -> new IllegalArgumentException(RecipeConstants.ID_MUST_NOT_BE_ZERO_OR_NEGATIVE));
        recipeRepository.findById(recipeId)
                .orElseThrow(() -> new RecipeClassExceptionHandle(RecipeConstants.RECIPE_NOT_FOUND_FOR_ID + recipeId));
        recipeRepository.deleteById(recipeId);
    }

        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new RecipeClassExceptionHandle("Recipe not found for RecipeId: " + recipeId));

        recipeRepository.delete(recipe);
    }
    @Override
    public void deleteRecipesByCategory(String category) throws ResourceNotFoundException {
        String normalizedCategory = Optional.ofNullable(category)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category. The input should not be null."))
                .trim()
                .replaceAll("\\s+", " ");

        Optional.of(normalizedCategory)
                .filter(c -> !c.isEmpty())
                .orElseThrow(() -> new IllegalArgumentException("Invalid category. The input should not be empty."));

        Optional.of(normalizedCategory)
                .filter(c -> c.matches("^[\\p{L}\\d .'-]+$"))
                .orElseThrow(() -> new IllegalArgumentException("Invalid category. The input should contain only valid characters."));

        List<Recipe> recipes = recipeRepository.findByCategory(normalizedCategory);
        Optional.ofNullable(recipes)
                .filter(r -> !r.isEmpty())
                .orElseThrow(() -> new ResourceNotFoundException("No recipes found under category: " + normalizedCategory));

        recipeRepository.deleteAll(recipes);
    }
        @Override
    public List<RecipeDto> getAllRecipes() throws ResourceNotFoundException {
        List<Recipe> recipes = recipeRepository.findAll();
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException(RecipeConstants.NO_RECIPES_FOUND);
        }
        return recipes.stream()
                .map(recipe -> objectMapper.convertValue(recipe, RecipeDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<RecipeDto> getRecipesByCategory(String category) throws ResourceNotFoundException {
        List<Recipe> recipes = recipeRepository.findByCategory(category);
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException(RecipeConstants.NO_RECIPES_FOUND_UNDER_CATEGORY + category);
        }
        return recipes.stream()
                .map(recipe -> objectMapper.convertValue(recipe, RecipeDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public RecipeDto getRecipeById(int id) throws ResourceNotFoundException {
        if (id < 0) {
            throw new IllegalArgumentException(RecipeConstants.ID_POSITIVE_NUMBER);
        }
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(RecipeConstants.NO_RECIPE_FOUND_WITH_ID + id));
        return objectMapper.convertValue(recipe, RecipeDto.class);
    }

    @Override
    public List<RecipeDto> getRecipesByTag(String tag) throws ResourceNotFoundException {
        List<Recipe> recipes = recipeRepository.findByTag(tag);
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException(RecipeConstants.NO_RECIPES_FOUND_UNDER_TAG + tag);
        }
        return recipes.stream()
                .map(recipe -> objectMapper.convertValue(recipe, RecipeDto.class))
                .collect(Collectors.toList());
    }

}


