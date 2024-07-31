Feature: Get Recipe Details

  As a user, I want to be able to search for a recipe by its name, so that I can view its details.

  Scenario: Search for an existing recipe
    Given I have a valid recipe name "Pasta"
    When I send a GET request to "/recipes" with the recipe name "Pasta"
    Then I should receive a status code of 200 OK
    And the response should contain the message "Recipe found."
    And the response should contain the following details:
      | name            | description                | category | ingredientsList           | preparationTime | servingSize |
      | "Pasta"         | "Delicious pasta recipe"   | "Main"   | "Pasta, Tomato Sauce"    | "20 minutes"    | "4 servings"|

  Scenario: Search for a non-existing recipe
    Given I have a recipe name "NonExistentRecipe"
    When I send a GET request to "/recipes" with the recipe name "NonExistentRecipe"
    Then I should receive a status code of 404 Not Found
    And the response should contain the message "No recipe found with the provided name."

  Scenario: Search with invalid input
    Given I have an invalid recipe name ""
    When I send a GET request to "/recipes" with the recipe name ""
    Then I should receive a status code of 400 Bad Request
    And the response should contain the message "Invalid search. The input should not be empty and should contain only valid characters."
