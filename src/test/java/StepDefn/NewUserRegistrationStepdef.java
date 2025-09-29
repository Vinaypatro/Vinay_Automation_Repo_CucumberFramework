package StepDefn;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static Pages.LoginPage.*;
import static Pages.RegistrationPage.*;

public class NewUserRegistrationStepdef {

    @When("^User clicks on New registartion button")
    public static void click_NewRegistartionButton() throws InterruptedException {
        click_newUserRegistrationButton();
    }

    @Then("^User should be able to view the registartion page")
    public static void isLandedOnNewRegistrationPage() throws InterruptedException {
        isVisibleregistartionPageTitle();
    }


}
