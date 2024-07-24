package com.epam.recipe_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Max;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;
import java.util.List;
import jakarta.persistence.Table;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "recipe")
public class RecipeDto {

    private Integer id;

    @NotBlank(message = "Please provide a name for the recipe")
    @Size(min = 3, message = "The recipe name must be at least 3 characters long")
    private String name;

    @NotBlank(message = "Please provide a description for the recipe")
    private String description;

    @NotBlank(message = "Please specify a category for the recipe")
    private String category;

    @NotEmpty(message = "Please provide a list of ingredients for the recipe")
    private List<String> ingredients;

    @NotNull(message = "Please specify the preparation time for the recipe")
    @Max(value = 2160, message = "The preparation time cannot exceed 2160 minutes")
    private Integer preparationTime;

    @NotNull(message = "Please specify the serving size for the recipe")
    private Integer servingSize;
}