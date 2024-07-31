package api.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;



@RunWith(Cucumber.class)
@CucumberOptions(
        features = "features_api/recipe_update.feature",
        glue = "stepdefinitions",
        plugin={"pretty","html:target/cucucmber.html","json:target/cucumber.json"}
)
public class TestRunner {
}
