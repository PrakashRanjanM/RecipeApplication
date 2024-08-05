package com.epam.recipe_service.dto;


import com.epam.recipe_service.constants.RecipeConstants;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "recipes")
public class RecipeDto {

    private Integer id;

    @NotBlank(message = RecipeConstants.NAME_REQUIRED)
    @Size(min = 3, message = RecipeConstants.NAME_MIN_LENGTH)
    @Pattern(regexp = "^[a-zA-Z0-9 ]*$", message = RecipeConstants.NAME_PATTERN)
    private String name;

    @NotBlank(message = RecipeConstants.DESCRIPTION_REQUIRED)
    @Size(min = 50, max = 6000, message = RecipeConstants.DESCRIPTION_SIZE)
    private String description;

    @NotBlank(message = RecipeConstants.CATEGORY_REQUIRED)
    private String category;

    @NotEmpty(message = RecipeConstants.INGREDIENTS_REQUIRED)
    private List<String> ingredients;

    @NotNull(message = RecipeConstants.PREPARATION_TIME_REQUIRED)
    @Max(value = 2160, message = RecipeConstants.PREPARATION_TIME_MAX)
    @Min(value = 5, message = RecipeConstants.PREPARATION_TIME_MIN)
    private Integer preparationTime;

    @NotEmpty(message = RecipeConstants.TAG_REQUIRED)
    private String tag;
}
