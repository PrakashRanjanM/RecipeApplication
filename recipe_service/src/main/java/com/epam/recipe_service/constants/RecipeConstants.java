package com.epam.recipe_service.constants;

    public class RecipeConstants {
        public static final String INVALID_SEARCH_NULL = "Invalid search. The input should not be null.";
        public static final String INVALID_SEARCH_EMPTY = "Invalid search. The input should not be empty.";
        public static final String INVALID_SEARCH_CHARACTERS = "Invalid search. The input should contain only valid characters.";
        public static final String PREPARATION_TIME_ERROR = "Preparation time must be greater than zero";
        public static final String RECIPE_NOT_FOUND_FOR_ID = "Recipe not found for RecipeId: ";
        public static final String NO_RECIPES_FOUND = "No recipes found";
        public static final String NO_RECIPES_FOUND_UNDER_CATEGORY = "No recipes found under category: ";
        public static final String NO_RECIPES_FOUND_UNDER_TAG = "No recipes found under tag: ";
        public static final String ID_POSITIVE_NUMBER = "Id must be a positive number";
        public static final String NO_RECIPE_FOUND_WITH_ID = "No recipe found with id: ";
        public static final String NO_RECIPES_FOUND_WITH_NAME =  "No recipes found with name: ";
        public static final String ERROR_CONVERSION_ENTITY_TO_DTO = "Error converting RecipeEntity to RecipeDto";
        public static final String RECIPE_NOT_EXIST = "Recipe: %s does not exist.";
        public static final String ID_MUST_NOT_BE_NULL = "Id must not be null";
        public static final String ID_MUST_NOT_BE_ZERO_OR_NEGATIVE = "Id must not be zero or negative";
        public static final String RECIPE_DELETED_SUCCESS = "Recipe successfully deleted";
        public static final String NAME_REQUIRED = "Please provide a name for the recipe";
        public static final String NAME_MIN_LENGTH = "The recipe name must be at least 3 characters long";
        public static final String NAME_PATTERN = "Name must not contain special characters";
        public static final String DESCRIPTION_REQUIRED = "Please provide a description for the recipe";
        public static final String DESCRIPTION_SIZE = "Description should be between 50-6000 characters.";
        public static final String CATEGORY_REQUIRED = "Please specify a category for the recipe.";
        public static final String INGREDIENTS_REQUIRED = "Please provide a list of ingredients for the recipe.";
        public static final String PREPARATION_TIME_REQUIRED = "Please specify the preparation time for the recipe.";
        public static final String PREPARATION_TIME_MAX = "The preparation time cannot exceed 2160 minutes.";
        public static final String PREPARATION_TIME_MIN = "The preparation time must me more than 5 minutes.";
        public static final String TAG_REQUIRED = "Please provide a tag for the recipe.";
        public static final String INVALID_CATEGORY_NULL = "Invalid category. The input should not be null.";
        public static final String INVALID_CATEGORY_EMPTY = "Invalid category. The input should not be empty.";
        public static final String INVALID_CATEGORY_CHARACTERS = "Invalid category. The input should contain only valid characters.";
        public static final String RECIPES_DELETED_BY_CATEGORY = "Recipes successfully deleted under category: %s";
        public static final String RECIPE_OR_CATEGORY_REQUIRED = "Please provide either a recipe ID or a category to delete.";


    }


