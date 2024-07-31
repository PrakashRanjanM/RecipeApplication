Feature: Upload Recipe API

  As a user, I want to be able to upload my own recipe to the recipe management system via the API, so that others can view and use my recipes.

  Background:
    Given I am authenticated with valid credentials

  Scenario: Upload Recipe Successfully
    When I send a POST request to "/recipes" with the following recipe details:
      | name             | description                    | category | ingredientsList                 | preparationTime | servingSize |
      | "Pasta"          | "Delicious pasta recipe"       | "Main"   | "Pasta, Tomato Sauce"          | "20 minutes"    | "4 servings"|
    Then the response status code should be 201
    And the response should contain the message "Recipe: 'Pasta' was uploaded Successfully!!"
#    And the recipe "Pasta" should be publicly available and properly categorized

  Scenario: Upload Recipe with Missing Information
    When I send a POST request to "/recipes" with the following incomplete recipe details:
      | name    | description              | category | ingredientsList | preparationTime | servingSize |
      | "Salad" | "Healthy vegetable salad"| ""       | ""              | "10 minutes"    | "2 servings"|
    Then the response status code should be 400
    And the response should contain the message "Failed to upload the recipe. Please try again."
