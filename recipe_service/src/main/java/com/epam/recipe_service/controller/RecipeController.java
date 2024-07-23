package com.epam.recipe_service.controller;

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.dto.RecipeResponse;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;
import com.fasterxml.jackson.databind.JsonMappingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("recipes")
public class RecipeController {


    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @PutMapping("{id}")
    public ResponseEntity<RecipeResponse> updateRecipe(@PathVariable Integer id, @RequestBody RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException {
        RecipeResponse recipeResponse = recipeService.updateRecipe(id, recipeDto);
        return new ResponseEntity<>(recipeResponse, HttpStatus.OK);
    }
}
