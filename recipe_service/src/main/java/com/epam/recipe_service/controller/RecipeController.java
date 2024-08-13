package com.epam.recipe_service.controller;

import com.epam.recipe_service.constants.RecipeConstants;
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.handler.RecipeClassExceptionHandle;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;
import com.fasterxml.jackson.databind.JsonMappingException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("recipes")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping("name")
    public ResponseEntity<List<RecipeDto>> getRecipeByName(@RequestParam String name) {
        return new ResponseEntity<>(recipeService.getRecipesByName(name), HttpStatus.OK);
    }

    @GetMapping("preparation-time")
    public ResponseEntity<List<RecipeDto>> getRecipeByPreparationTime(@RequestParam Integer preparationTime) {
        return new ResponseEntity<>(recipeService.getRecipesByPreparationTime(preparationTime), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<RecipeDto> uploadRecipe(@Valid @RequestBody RecipeDto recipeDto) {
        return new ResponseEntity<>(recipeService.createRecipe(recipeDto), HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<RecipeDto> updateRecipe(@PathVariable Integer id, @Valid @RequestBody RecipeDto recipeDto) throws JsonMappingException {
        recipeDto.setId(id);
        return ResponseEntity.ok(recipeService.updateRecipe(id, recipeDto));
    }

    @GetMapping
    public ResponseEntity<List<RecipeDto>> getAllRecipes() throws ResourceNotFoundException {
        return ResponseEntity.ok(recipeService.getAllRecipes());
    }

    @GetMapping("category")
    public ResponseEntity<List<RecipeDto>> getRecipesByCategory(@RequestParam String category) throws ResourceNotFoundException {
        return ResponseEntity.ok(recipeService.getRecipesByCategory(category));
    }

    @GetMapping("id")
    public ResponseEntity<RecipeDto> getRecipeById(@RequestParam int id) throws ResourceNotFoundException {
        return ResponseEntity.ok(recipeService.getRecipeById(id));
    }

    @GetMapping("tag")
    public ResponseEntity<List<RecipeDto>> getRecipesByTag(@RequestParam String tag) throws ResourceNotFoundException {
        return ResponseEntity.ok(recipeService.getRecipesByTag(tag));
    }
    @DeleteMapping
    public ResponseEntity<String> deleteRecipes(@RequestParam Optional<Integer> recipeId,
                                                @RequestParam Optional<String> category) {
        if (!recipeId.isPresent() && !category.isPresent()) {
            return ResponseEntity.badRequest().body(RecipeConstants.RECIPE_OR_CATEGORY_REQUIRED);
        }

        return recipeId.map(id -> {
            recipeService.deleteRecipeById(id);
            return ResponseEntity.ok(RecipeConstants.RECIPE_DELETED_SUCCESS);
        }).orElseGet(() -> category.map(cat -> {
            recipeService.deleteRecipesByCategory(cat);
            return ResponseEntity.ok(String.format(RecipeConstants.RECIPES_DELETED_BY_CATEGORY, cat));
        }).orElse(ResponseEntity.badRequest().body(RecipeConstants.RECIPE_OR_CATEGORY_REQUIRED)));
    }
}

