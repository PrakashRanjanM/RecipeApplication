package com.epam.recipe_service.util;


import com.epam.recipe_service.dto.RecipeDto;
import com.epam.recipe_service.entity.RecipeEntity;

public class GetTestObjects {

    public static RecipeEntity getRecipeEntity() {
        return RecipeEntity.builder()
                .id(1)
                .name("title")
                .description("description")
                .category("category")
                .ingredientsList(null)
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
                .ingredientsList(null)
                .preparationTime(10)
                .servingSize(2)
                .build();
    }
}
