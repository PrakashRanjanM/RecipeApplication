package com.epam.recipe_service.util;

<<<<<<< HEAD

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;

import java.util.Arrays;
import java.util.List;

public class GetTestObjects {

    public static Recipe getRecipe() {

        return Recipe.builder()
                .id(1)
=======
import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;

import java.util.List;

public class GetTestObjects {
    public static Recipe getRecipeEntity() {
        return Recipe.builder()
>>>>>>> 4e05a88 (did some refactoring)
                .name("title")
                .description("description")
                .category("category")
                .ingredientsList(List.of("some", "Ingredients"))
                .preparationTime(10)
<<<<<<< HEAD
                .ingredientsList(null)
                .preparationTime(30)
=======
                .servingSize(2)
>>>>>>> 4e05a88 (did some refactoring)
                .build();
    }

    public static RecipeDto getRecipeDto() {
        return RecipeDto.builder()
<<<<<<< HEAD
                .id(1)
                .name("title")
                .description("descriptiondescriptiondescriptiondescriptiondescriptiondescriptiondescriptiondescription")
                .category("category")
                .ingredients(List.of("some", "Ingredients"))
                .preparationTime(10)
                .build();
    }

    public static RecipeDto getInvalidRecipeDto(){

        return RecipeDto.builder()
                .category("")
                .description("A rich chocolate cake for special occasions")
                .ingredients(Arrays.asList("Flour", "Sugar", "Cocoa Powder", "Baking Powder", "Eggs", "Milk", "Vegetable Oil", "Vanilla Extract"))
                .name("Chocolate Cake")
                .preparationTime(90)
                .build();
    }
}
=======
                .name("title")
                .description("description")
                .category("category")
                .ingredientsList(List.of("some", "Ingredients"))
                .preparationTime(10)
                .servingSize(2)
                .build();
    }
}
>>>>>>> 4e05a88 (did some refactoring)
