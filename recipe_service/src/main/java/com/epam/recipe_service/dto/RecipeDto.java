package com.epam.recipe_service.dto;


import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "recipe")
public class RecipeDto {


    private Integer id;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 3, message = "Name must be at least 3 characters long")
    private String name;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @NotBlank(message = "Category cannot be blank")
    private String category;

    @NotEmpty(message = "Ingredients list cannot be empty")
    private List<String> ingredientsList;

    @NotNull(message = "Preparation time cannot be null")
    @Max(value = 2160, message = "Preparation time cannot be more than 2160")
    private Integer preparationTime;

    @NotNull(message = "Serving size cannot be null")
    private Integer servingSize;
}