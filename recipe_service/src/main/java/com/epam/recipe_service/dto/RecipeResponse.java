package com.epam.recipe_service.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class RecipeResponse {
    private String message;
    private List<RecipeDto> recipes;


}