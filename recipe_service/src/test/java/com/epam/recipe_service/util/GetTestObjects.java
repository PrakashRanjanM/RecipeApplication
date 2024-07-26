package com.epam.recipe_service.util;

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;

import java.util.Arrays;
import java.util.List;

public class GetTestObjects {
    public static Recipe getRecipe() {
        return Recipe.builder()
                .name("title")
                .description("description")
                .category("category")
                .ingredientsList(List.of("some", "Ingredients"))
                .preparationTime(10)
                .ingredientsList(null)
                .preparationTime(30)
                .build();
    }

    public static RecipeDto getRecipeDto() {
        return RecipeDto.builder()
                .id(1)
                .name("title")
                .description("descriptiondescriptiondescriptiondescriptiondescriptiondescriptiondescriptiondescription")
                .category("category")
                .ingredients(List.of("some", "Ingredients"))
                .preparationTime(10)
                .tag("tag")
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