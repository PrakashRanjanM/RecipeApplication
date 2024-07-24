package com.epam.recipe_service.controller;

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;
import com.fasterxml.jackson.databind.JsonMappingException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("recipes")
public class RecipeController {


    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @PutMapping("{id}")
    public ResponseEntity<RecipeDto> updateRecipe(@PathVariable Integer id,  @Valid @RequestBody RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException {
        RecipeDto updatedRecipeDto = recipeService.updateRecipe(id, recipeDto);
        return new ResponseEntity<>(updatedRecipeDto, HttpStatus.OK);
    }
}
