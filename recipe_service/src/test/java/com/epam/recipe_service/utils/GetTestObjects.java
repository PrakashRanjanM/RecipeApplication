package com.epam.recipe_service.utils;

import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.RecipeEntity;

import java.util.List;

public class GetTestObjects {
    public static RecipeEntity getRecipeEntity() {
        return RecipeEntity.builder()
                .id(1)
                .name("title")
                .description("description")
                .category("category")
                .ingredientsList(List.of("some", "Ingredients"))
                .preparationTime(10)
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
                .preparationTime(10)
                .servingSize(2)
                .build();
    }

}
