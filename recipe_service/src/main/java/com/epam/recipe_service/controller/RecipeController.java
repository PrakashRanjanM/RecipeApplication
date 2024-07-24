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
import com.epam.recipe_service.dto.RecipeResponse;
import com.epam.recipe_service.handler.ResourceNotFoundException;
import com.epam.recipe_service.service.RecipeService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

>>>>>>> 0a57f52 (refactoring of test cases)
@RestController
@RequestMapping("/recipes")
public class RecipeController {

<<<<<<< HEAD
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
=======
=======
    private static final Logger log = LoggerFactory.getLogger(RecipeController.class);
>>>>>>> 690f9d5 (Minor Changes)
    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping
    public ResponseEntity<RecipeResponse> getAllRecipes() throws ResourceNotFoundException {
        return ResponseEntity.ok(recipeService.getAllRecipes());
    }

    @GetMapping("category")
    public ResponseEntity<RecipeResponse> getRecipesByCategory(@RequestParam String category) throws ResourceNotFoundException {
        log.warn(category);
        return ResponseEntity.ok(recipeService.getRecipesByCategory(category));
    }
>>>>>>> 0a57f52 (refactoring of test cases)

}