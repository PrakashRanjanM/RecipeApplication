package com.epam.recipe_service.controller;

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.fasterxml.jackson.databind.JsonMappingException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("recipes")
public class RecipeController {
    
        private final RecipeService recipeService;

        public RecipeController(RecipeService recipeService) {
            this.recipeService = recipeService;
        }

        @GetMapping("/{name}")
        public ResponseEntity<List<RecipeDto>> getRecipeByName(@PathVariable String name) {
            List<RecipeDto> recipes = recipeService.getRecipesByName(name);
            return new ResponseEntity<>(recipes, HttpStatus.OK);
        }

        @GetMapping("/preparation-time/{time}")
        public ResponseEntity<List<RecipeDto>> getRecipeByPreparationTime(@PathVariable Integer time) {
            List<RecipeDto> recipes = recipeService.getRecipesByPreparationTime(time);
            return new ResponseEntity<>(recipes, HttpStatus.OK);
        }

        @PutMapping("{id}")
        public ResponseEntity<RecipeResponse> updateRecipe (@PathVariable Integer id, @RequestBody RecipeDto recipeDto) throws
        JsonMappingException, ResourceNotFoundException {
            RecipeResponse recipeResponse = recipeService.updateRecipe(id, recipeDto);
            return new ResponseEntity<>(recipeResponse, HttpStatus.OK);
        }


        @PostMapping
        public ResponseEntity<RecipeDto> uploadRecipe (@Valid @RequestBody RecipeDto recipeDto){
            return new ResponseEntity<>(recipeService.createRecipe(recipeDto), HttpStatus.CREATED);
        }

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @PutMapping("{id}")
    public ResponseEntity<RecipeDto> updateRecipe(@PathVariable Integer id,  @Valid @RequestBody RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException {
        RecipeDto updatedRecipeDto = recipeService.updateRecipe(id, recipeDto);
        return new ResponseEntity<>(updatedRecipeDto, HttpStatus.OK);
    }
}
