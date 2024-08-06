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
                .category("CHINESE")
                .ingredients(List.of("some", "Ingredients"))
                .preparationTime(10)
                .tag("tag")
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

    public static RecipeDto getInvalidRecipeDto() {

        return RecipeDto.builder()
                .category("")
                .description("A rich chocolate cake for special occasions")
                .ingredients(Arrays.asList("Flour", "Sugar", "Cocoa Powder", "Baking Powder", "Eggs", "Milk", "Vegetable Oil", "Vanilla Extract"))
                .name("Chocolate Cake")
                .preparationTime(90)
                .tag("cake")
                .build();
    }

    public static Recipe getSampleRecipe() {
        Recipe recipe = new Recipe();
        recipe.setId(1);
        recipe.setName("Sample Recipe");
        recipe.setDescription("This is a sample recipe description.");
        return recipe;
    }

    public static Integer getValidRecipeId() {
        return 1;
    }

    public static Integer getInvalidRecipeId() {
        return -1;
    }

    public static Integer getZeroRecipeId() {
        return 0;
    }

    public static Integer getNullRecipeId() {
        return null;
    }

    public static Recipe getSampleRecipeByCategory() {
        Recipe recipe = new Recipe();
        recipe.setId(1);
        recipe.setName("Sample Recipe");
        recipe.setDescription("This is a sample recipe description.");
        return recipe;
    }

    public static List<Recipe> getSampleRecipesList() {
        return Arrays.asList(getSampleRecipe(), getSampleRecipe());
    }

    public static String getValidCategory() {
        return "Indian";
    }

    public static String getNullCategory() {
        return null;
    }

    public static String getEmptyCategory() {
        return "   ";
    }

    public static String getInvalidCharactersCategory() {
        return "Indian@123";
    }

    public static String getNoRecipesFoundCategory() {
        return "Indian";
    }
}