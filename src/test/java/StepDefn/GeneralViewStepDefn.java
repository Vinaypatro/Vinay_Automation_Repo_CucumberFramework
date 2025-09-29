package StepDefn;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

import static Pages.GeneralViewPage.*;
import static Pages.HomePage.*;

public class GeneralViewStepDefn {

    @Given("User Navigates to the Online products page")
    public static void navigateToOnlineProductPage() throws InterruptedException {
        click_HamburgerMenu();
        click_onlineProductsLink();
    }

    @When("User clicks on Formal shoes dropdown")
    public static void expandFormalShoesIcon() throws InterruptedException {
        click_formalShoesExpandIcon();
    }

    @Then("User should be able to view the Products")
    public static void viewFormalShoes(){
        getFormalShoesNames();
    }
}
