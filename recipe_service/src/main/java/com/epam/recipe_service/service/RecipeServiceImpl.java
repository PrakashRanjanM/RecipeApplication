package com.epam.recipe_service.service;

<<<<<<< HEAD

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


=======
import com.epam.recipe_service.entity.RecipeEntity;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.repository.RecipeRepository;

import org.springframework.stereotype.Service;
import java.util.List;
>>>>>>> 2b0f9e8 (changed naming convention of test cases appropriately and created service and repository methods for GET API)

@Service
public class RecipeServiceImpl implements RecipeService {

<<<<<<< HEAD
    private final ObjectMapper objectMapper;
    private final RecipeRepository recipeRepository;

    @Autowired
    public RecipeServiceImpl(ObjectMapper objectMapper, RecipeRepository recipeRepository) {
        this.objectMapper = objectMapper;
        this.recipeRepository = recipeRepository;
    }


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

    public RecipeDto createRecipe(RecipeDto recipeDto){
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
    public List<RecipeDto> getRecipesByCategory(String category) throws ResourceNotFoundException{
        List<Recipe> recipes = recipeRepository.findByCategory(category);
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found under category: " + category);
        }
        return recipes.stream()
                .map(recipe -> objectMapper.convertValue(recipe, RecipeDto.class))
                .collect(Collectors.toList());
    }


=======
    private final RecipeRepository recipeRepository;

    public RecipeServiceImpl(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @Override
    public List<RecipeEntity> getAllRecipes() throws ResourceNotFoundException {
        List<RecipeEntity> recipes = recipeRepository.findAll();
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found");
        }
        return recipes;
    }

    @Override
    public List<RecipeEntity> getRecipesByCategory(String category) throws ResourceNotFoundException{
        List<RecipeEntity> recipes = recipeRepository.findByCategory(category);
        if (recipes.isEmpty()) {
            throw new ResourceNotFoundException("No recipes found under category: " + category);
        }
        return recipes;
    }
>>>>>>> 2b0f9e8 (changed naming convention of test cases appropriately and created service and repository methods for GET API)
}
