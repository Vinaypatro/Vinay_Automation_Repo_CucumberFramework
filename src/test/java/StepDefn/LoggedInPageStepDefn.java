package StepDefn;

import Utilities.BrowserDriver;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import static Pages.LoggedInPage.*;

public class LoggedInPageStepDefn extends BrowserDriver {

    @Then("^User should be able to view product category page")
    public static void viewProductCategoryPage(){
        sneakers_isVisible();
        sportShoes_isVisible();
        formalShoes_isVisible();
    }
}
