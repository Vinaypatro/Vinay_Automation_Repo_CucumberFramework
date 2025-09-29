package StepDefn;

import Pages.LoginPage.*;
import io.cucumber.java.en.When;

import static Pages.LoginPage.*;


public class LoginPageStepDefn {


     @When("^User successfully enters login details")
     public static void enter_Login_Details() throws InterruptedException{
         enter_username();
         enter_password();
         click_loginButton();
     }



}
