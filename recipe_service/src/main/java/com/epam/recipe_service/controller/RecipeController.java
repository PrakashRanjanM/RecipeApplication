package com.epam.recipe_service.controller;

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.service.RecipeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("recipes")
@Slf4j
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping("/{name}")
    public ResponseEntity<List<RecipeDto>> getRecipeByName(@PathVariable String name) {
        log.info("Fetching recipes with name: {}", name);
        List<RecipeDto> recipes = recipeService.getRecipesByName(name);
        return new ResponseEntity<>(recipes, HttpStatus.OK);
    }

    @GetMapping("/preparation-time/{time}")
    public ResponseEntity<List<RecipeDto>> getRecipeByPreparationTime(@PathVariable Integer time) {
        log.info("Fetching recipes with preparation time: {}", time);
        List<RecipeDto> recipes = recipeService.getRecipesByPreparationTime(time);
        return new ResponseEntity<>(recipes, HttpStatus.OK);
    }
}
