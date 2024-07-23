package com.epam.recipe_service.service;

import com.epam.recipe_service.dto.RecipeDto;
<<<<<<< HEAD
import com.epam.recipe_service.entity.Recipe;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Autowired;
=======
import com.epam.recipe_service.dto.RecipeResponse;
import com.epam.recipe_service.entity.RecipeEntity;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
>>>>>>> 0a57f52 (refactoring of test cases)
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
<<<<<<< HEAD

=======
>>>>>>> 0a57f52 (refactoring of test cases)

@Service
public class RecipeServiceImpl implements RecipeService{

    private final ObjectMapper objectMapper;
    private final RecipeRepository recipeRepository;
    private final ObjectMapper objectMapper;

<<<<<<< HEAD
    @Autowired
    public RecipeServiceImpl(ObjectMapper objectMapper, RecipeRepository recipeRepository) {
        this.objectMapper = objectMapper;
=======
    public RecipeServiceImpl(RecipeRepository recipeRepository, ObjectMapper objectMapper) {
>>>>>>> 0a57f52 (refactoring of test cases)
        this.recipeRepository = recipeRepository;
        this.objectMapper = objectMapper;
    }

<<<<<<< HEAD

    public List<RecipeDto> getRecipesByName(String name) throws ResourceNotFoundException {
        if (name == null) {
            throw new IllegalArgumentException("Recipe name must not be null");
        }

        List<Recipe> recipeEntities = recipeRepository.findByName(name);
        if (recipeEntities.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found with name: " + name);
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
    public List<RecipeDto> getRecipesByPreparationTime(int preparationTime) throws ResourceNotFoundException {
        if (preparationTime <= 0) {
            throw new IllegalArgumentException("Preparation time must be greater than zero");
        }

        List<Recipe> recipeEntities = recipeRepository.findByPreparationTime(preparationTime);
        if (recipeEntities.isEmpty()) {
            throw new ResourceNotFoundException("Recipe with preparation time " + preparationTime + " not found");
        }

        try {
            return recipeEntities.stream()
                    .map(entity -> objectMapper.convertValue(entity, RecipeDto.class))
                    .toList();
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
    public List<RecipeDto> getRecipesByCategory(String category) throws ResourceNotFoundException {
        List<Recipe> recipes = recipeRepository.findByCategory(category);
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found under category: " + category);
        }
        return recipes.stream()
                .map(recipe -> objectMapper.convertValue(recipe, RecipeDto.class))
                .collect(Collectors.toList());
=======
    @Override
    public RecipeResponse getAllRecipes() throws ResourceNotFoundException {
        List<RecipeEntity> recipes = recipeRepository.findAll();
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found");
        }
        List<RecipeDto> recipeDtos = recipes.stream()
                .map(recipe -> objectMapper.convertValue(recipe, RecipeDto.class))
                .collect(Collectors.toList());
        return new RecipeResponse("Successfully retrieved " + recipeDtos.size() + " recipes.", recipeDtos);
    }

    @Override
    public RecipeResponse getRecipesByCategory(String category) throws ResourceNotFoundException{
        List<RecipeEntity> recipes = recipeRepository.findByCategory(category);
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found under category: " + category);
        }
        List<RecipeDto> recipeDtos = recipes.stream()
                .map(recipe -> objectMapper.convertValue(recipe, RecipeDto.class))
                .collect(Collectors.toList());
        return new RecipeResponse(recipeDtos.size() + " recipes found under category: " + category, recipeDtos);
>>>>>>> 0a57f52 (refactoring of test cases)
    }


}