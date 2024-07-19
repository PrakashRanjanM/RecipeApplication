package com.epam.recipe_service.controller;

<<<<<<< HEAD
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;
import com.fasterxml.jackson.databind.JsonMappingException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
=======
import com.epam.recipe_service.entity.RecipeEntity;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)

@RestController
@RequestMapping("recipes")
public class RecipeController {
<<<<<<< HEAD
    
        private final RecipeService recipeService;

        public RecipeController(RecipeService recipeService) {
            this.recipeService = recipeService;
        }

        @GetMapping("name")
        public ResponseEntity<List<RecipeDto>> getRecipeByName(@RequestParam String name) {
            return new ResponseEntity<>(recipeService.getRecipesByName(name), HttpStatus.OK);
        }

        @GetMapping("preparation-time")
        public ResponseEntity<List<RecipeDto>> getRecipeByPreparationTime(@RequestParam Integer time) {
            return new ResponseEntity<>(recipeService.getRecipesByPreparationTime(time), HttpStatus.OK);
        }

        @PostMapping
        public ResponseEntity<RecipeDto> uploadRecipe (@Valid @RequestBody RecipeDto recipeDto){
            return new ResponseEntity<>(recipeService.createRecipe(recipeDto), HttpStatus.CREATED);
        }

        @PutMapping("{id}")
        public ResponseEntity<RecipeDto> updateRecipe(@PathVariable Integer id,  @Valid @RequestBody RecipeDto recipeDto) throws JsonMappingException, ResourceNotFoundException {
            return new ResponseEntity<>(recipeService.updateRecipe(id, recipeDto), HttpStatus.OK);
        }

        @GetMapping
        public ResponseEntity<List<RecipeDto>> getAllRecipes() throws ResourceNotFoundException {
            return ResponseEntity.ok(recipeService.getAllRecipes());
        }

        @GetMapping("category")
        public ResponseEntity<List<RecipeDto>> getRecipesByCategory(@RequestParam String category) throws ResourceNotFoundException {
            return ResponseEntity.ok(recipeService.getRecipesByCategory(category));
        }
}
=======

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllRecipes() throws ResourceNotFoundException {
        List<RecipeEntity> recipes = recipeService.getAllRecipes();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Successfully retrieved " + recipes.size() + " recipes.");
        response.put("recipes", recipes);
        return ResponseEntity.ok(response);
    }

    @GetMapping("category/{categoryName}")
    public ResponseEntity<Map<String, Object>> getRecipesByCategory(@PathVariable String categoryName) throws ResourceNotFoundException {
        List<RecipeEntity> recipes = recipeService.getRecipesByCategory(categoryName);
        Map<String, Object> response = new HashMap<>();
        response.put("message", recipes.size() + " recipes found under category: " + categoryName);
        response.put("recipes", recipes);
        return ResponseEntity.ok(response);
    }

}








>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
