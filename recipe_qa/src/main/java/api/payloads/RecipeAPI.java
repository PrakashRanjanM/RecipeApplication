package api.payloads;

import api.client.Recipe;
import common.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.io.IOException;
import static io.restassured.RestAssured.given;

public class RecipeAPI {
    private static RecipeAPI instance;
    private String baseUrl;
    private String recipeName;

    private RecipeAPI() throws IOException {
        this.baseUrl = ConfigManager.getInstance().getProperty("baseUrl");
    }

    public static RecipeAPI getInstance() throws IOException {
        if (instance == null) {
            instance = new RecipeAPI();
        }
        return instance;
    }

    public void setRecipeName(String recipeName) {
        this.recipeName = recipeName;
    }

    public Response getRecipeByName(String endpoint, String name) {
        return RestAssured.given()
                .queryParam("name", name)
                .when()
                .get(baseUrl + endpoint);
    }
    public Response uploadRecipe(Recipe recipe) throws IOException {

//      String authToken = ConfigManager.getInstance().getProperty("auth.token");

        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
//                .header("Authorization", "Bearer " + authToken)
                .body(recipe)
                .post("/recipes");
    }
}

