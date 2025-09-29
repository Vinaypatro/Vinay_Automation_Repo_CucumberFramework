package StepDefn;

import io.cucumber.java.en.Given;
import static Pages.HomePage.*;

public class HomePageStepDef {

    @Given("^User Navigates to the Login page")
    public void navigate_to_login_page() throws InterruptedException {
        click_HamburgerMenu();
        click_SignInPortalLink();
    }
}
