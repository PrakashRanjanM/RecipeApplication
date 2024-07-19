package api.stepdefinitions;

import api.client.Recipe;
import api.payloads.RecipeAPI;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.junit.Assert;
import java.io.IOException;
import java.util.Map;

public class GetRecipeSteps {
    private final RecipeAPI recipeAPI;
    private Response response;

    public GetRecipeSteps() throws IOException {
        recipeAPI = RecipeAPI.getInstance();
    }

    @Given("I have a valid recipe name {string}")
    public void validRecipeName(String name) {
        recipeAPI.setRecipeName(name);
    }

    @When("I send a GET request to {string} with the recipe name {string}")
    public void sendGetRequestWithName(String endpoint, String name) {
        response =   recipeAPI.getRecipeByName(endpoint, name);
    }

    @Then("I should receive a status code of {int} OK")
    public void shouldReceiveStatusOk(Integer status) {
        Assert.assertEquals(status.intValue(), response.getStatusCode());
    }

    @Then("the response should contain the following details:")
    public void verifyRecipeDetails(Map<String,String> recipeDetails) {
        Recipe recipe = response.getBody().as(Recipe.class);
        Assert.assertEquals(recipeDetails.get("name"), recipe.getName());
        Assert.assertEquals(recipeDetails.get("description"), recipe.getDescription());
        Assert.assertEquals(recipeDetails.get("category"), recipe.getCategory());
        Assert.assertEquals(recipeDetails.get("ingredientsList"), recipe.getIngredientsList());
        Assert.assertEquals(recipeDetails.get("preparationTime"), recipe.getPreparationTime());
        Assert.assertEquals(recipeDetails.get("servingSize"), recipe.getServingSize());
    }

    @Given("I have a recipe name {string}")
    public void  givenRecipeName(String name) {
        recipeAPI.setRecipeName(name);

    }

    @Then("I should receive a status code of {int} Not Found")
    public void shouldReceiveNotFound(Integer status) {
        Assert.assertEquals(status.intValue(), response.getStatusCode());
    }

    @Given("I have an invalid recipe name {string}")
    public void invalidRecipeName(String name) {
        recipeAPI.setRecipeName(name);
    }

    @Then("I should receive a status code of {int} Bad Request")
    public void verifyBadRequestStatus(Integer status) {
        Assert.assertEquals(status.intValue(), response.getStatusCode());
    }
}
