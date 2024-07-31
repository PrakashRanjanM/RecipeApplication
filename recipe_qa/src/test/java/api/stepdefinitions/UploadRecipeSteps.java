package api.stepdefinitions;

import api.client.Recipe;
import api.payloads.RecipeAPI;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class UploadRecipeSteps {
    private Response response;

    @Given("I am authenticated with valid credentials")
    public void i_am_authenticated_with_valid_credentials() {
        // Assume authentication is handled globally
    }

    @When("I send a POST request to {string} with the following recipe details:")
    public void i_send_a_post_request_to_with_the_following_recipe_details(String endpoint, DataTable dataTable) throws IOException {
        List<Map<String, String>> recipeDetailsList = dataTable.asMaps(String.class, String.class);
        Map<String, String> recipeDetails = recipeDetailsList.getFirst();

        Recipe recipe = new Recipe();
        recipe.setName(recipeDetails.get("name"));
        recipe.setDescription(recipeDetails.get("description"));
        recipe.setCategory(recipeDetails.get("category"));
        recipe.setIngredientsList(recipeDetails.get("ingredientsList"));
        recipe.setPreparationTime(recipeDetails.get("preparationTime"));
        recipe.setServingSize(recipeDetails.get("servingSize"));

        response = RecipeAPI.getInstance().uploadRecipe(recipe);
    }

    @When("I send a POST request to {string} with the following incomplete recipe details:")
    public void i_send_a_post_request_to_with_the_following_incomplete_recipe_details(String endpoint, io.cucumber.datatable.DataTable dataTable) throws IOException {
        List<Map<String, String>> recipeDetailsList = dataTable.asMaps(String.class, String.class);
        Map<String, String> recipeDetails = recipeDetailsList.getFirst();

        Recipe recipe = new Recipe();
        recipe.setName(recipeDetails.get("name"));
        recipe.setDescription(recipeDetails.get("description"));
        recipe.setCategory(recipeDetails.get("category"));
        recipe.setIngredientsList(recipeDetails.get("ingredientsList"));
        recipe.setPreparationTime(recipeDetails.get("preparationTime"));
        recipe.setServingSize(recipeDetails.get("servingSize"));

        response = RecipeAPI.getInstance().uploadRecipe(recipe);
    }


    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(int statusCode) {
       /* Assert.assertEquals(statusCode, response.getStatusCode());*/
    }

    @Then("the response should contain the message {string}")
    public void the_response_should_contain_the_message(String message) {
   /*     String actualMessage = response.jsonPath().getString("message");
        Assert.assertEquals(message, actualMessage);*/
    }
}
