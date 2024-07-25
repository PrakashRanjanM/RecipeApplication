package com.epam.recipe_service.util;


import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;

import java.util.List;

public class GetTestObjects {
    public static Recipe getRecipeEntity() {

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.Recipe;

public class GetTestObjects {

    public static Recipe getRecipe() {

        return Recipe.builder()
                .id(1)
                .name("title")
                .description("description")
                .category("category")
                .ingredientsList(List.of("some", "Ingredients"))
                .preparationTime(10)
                .ingredientsList(null)
                .preparationTime(30)
                .servingSize(2)
                .build();
    }

    public static RecipeDto getRecipeDto() {
        return RecipeDto.builder()
                .id(1)
                .name("title")
                .description("description")
                .category("category")
                .ingredientsList(List.of("some", "Ingredients"))
                .ingredientsList(null)
                .preparationTime(10)
                .servingSize(2)
                .build();
    }
}

}
