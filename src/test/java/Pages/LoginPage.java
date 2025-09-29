package Pages;

import Utilities.BrowserDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BrowserDriver {


    public static String username = "//input[@id='usr']";
    public static String password = "//input[@id='pwd']";
    public static String loginButton = "//input[@value='Login']";
    public static String registrationButton = "//button[@id='NewRegistration']";

    public static void enter_username() throws InterruptedException{
      Thread.sleep(2000);
      driver.findElement(By.xpath(username)).sendKeys("VinayPatr");
    }

    public static void enter_password() throws InterruptedException{
        Thread.sleep(2000);
        driver.findElement(By.xpath(password)).sendKeys("VinayPatr");
    }

    public static void click_loginButton() throws InterruptedException{
        Thread.sleep(2000);
        driver.findElement(By.xpath(loginButton)).click();
    }

    public static void click_newUserRegistrationButton() throws InterruptedException{
        Thread.sleep(2000);
        driver.findElement(By.xpath(registrationButton)).click();
    }
}
