package com.epam.recipe_service.dto;

import lombok.*;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class RecipeResponse {
    private String message;
    private RecipeDto recipe;


}
