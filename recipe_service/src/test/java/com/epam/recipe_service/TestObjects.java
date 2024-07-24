package com.epam.recipe_service;

import java.util.Arrays;

public class TestObjects {


    public static RecipeDto getRecipeDto(){

        RecipeDto recipeDto = RecipeDto.builder()
                .category("Dessert")
                .description("A rich chocolate cake for special occasions")
                .ingredientsList(Arrays.asList("Flour", "Sugar", "Cocoa Powder", "Baking Powder", "Eggs", "Milk", "Vegetable Oil", "Vanilla Extract"))
                .name("Chocolate Cake")
                .servingSize(8)
                .preparationTime(90)
                .build();

        return recipeDto;
    }

    public static RecipeEntity getRecipeEntity(){

        RecipeEntity recipeEntity = RecipeEntity.builder()
                .category("Dessert")
                .description("A rich chocolate cake for special occasions")
                .ingredientsList(Arrays.asList("Flour", "Sugar", "Cocoa Powder", "Baking Powder", "Eggs", "Milk", "Vegetable Oil", "Vanilla Extract"))
                .name("Chocolate Cake")
                .servingSize(8)
                .preparationTime(90)
                .build();

        return recipeEntity;
    }

    public static RecipeDto getInvalidRecipeDto(){
        RecipeDto recipeDto = RecipeDto.builder()
                .category("")
                .description("A rich chocolate cake for special occasions")
                .ingredientsList(Arrays.asList("Flour", "Sugar", "Cocoa Powder", "Baking Powder", "Eggs", "Milk", "Vegetable Oil", "Vanilla Extract"))
                .name("Chocolate Cake")
                .servingSize(8)
                .preparationTime(90)
                .build();

        return recipeDto;
    }

}
