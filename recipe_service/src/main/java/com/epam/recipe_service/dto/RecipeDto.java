package com.epam.recipe_service.dto;

<<<<<<< HEAD
import jakarta.validation.constraints.*;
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
=======
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.List;

@Data
>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
@Table(name = "recipe")
public class RecipeDto {

    private Integer id;

<<<<<<< HEAD
    @NotBlank(message = "Please provide a name for the recipe")
    @Size(min = 3, message = "The recipe name must be at least 3 characters long")
    @Pattern(regexp = "^[a-zA-Z0-9 ]*$", message = "Name must not contain special characters")
    private String name;

    @NotBlank(message = "Please provide a description for the recipe")
    @Size(min = 50, max = 6000, message = "Description should be between 500-6000 characters.")
    private String description;

    @NotBlank(message = "Please specify a category for the recipe.")
    private String category;

    @NotEmpty(message = "Please provide a list of ingredients for the recipe.")
    private List<String> ingredients;

    @NotNull(message = "Please specify the preparation time for the recipe.")
    @Max(value = 2160, message = "The preparation time cannot exceed 2160 minutes.")
    @Min(value = 5, message = "The preparation time must me more than 5 minutes.")
    private Integer preparationTime;

}
=======
    @NotBlank
    @Size(min = 3)
    private String name;

    @NotBlank
    private String description;

    @NotBlank
    private String category;

    @NotEmpty
    private List<String> ingredientsList;

    @NotNull
    @Max(2160)
    private Integer preparationTime;

    @NotNull
    private Integer servingSize;
}
>>>>>>> 428d4c8 (implemented GET API by category and fetch all recipes methods for Recipe Servcie)
