package Runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/java/features",
            glue = {"utlity", "StepDefn"},
            plugin = {"pretty","html:target/cucumber-html-report","json:cucumber.json"}
)
public class testRunner {


}
