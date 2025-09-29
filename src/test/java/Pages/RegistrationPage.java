package Pages;

import Utilities.BrowserDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import static org.junit.Assert.assertEquals;

public class RegistrationPage extends BrowserDriver {

     public static String salutationDropdown = "//select[@id='Salutation']";
     public static String firstName = "input[@id='firstname']";
     public static String lastName = "input[@id='lastname']";
     public static String emailId = "input[@id='emailId']";
     public static String phoneNumber = "input[@id='contactNumber']";
     public static String submitButton = "//input[@value='submit']";
     public static String registartionPageTitle = "//center//h1";

     public static void isVisibleregistartionPageTitle() throws InterruptedException {
         Thread.sleep(2000);
         String getText = driver.findElement(By.xpath(registartionPageTitle)).getText();
         assertEquals("User Registration Page", getText);
     }

     public static void click_salutationDropdown() throws InterruptedException {
         Thread.sleep(2000);
         WebElement dropdown = driver.findElement(By.xpath(salutationDropdown));
         Select salutationDdown = new Select(dropdown);
         salutationDdown.selectByVisibleText("Mr");
     }


     public static void enter_firstName() throws InterruptedException{
         Thread.sleep(2000);
         driver.findElement(By.xpath(firstName)).sendKeys("Vinay");

     }

    public static void enter_lastName() throws InterruptedException{
        Thread.sleep(2000);
        driver.findElement(By.xpath(lastName)).sendKeys("Patro");
    }

    public static void enter_emailId() throws InterruptedException{
        Thread.sleep(2000);
        driver.findElement(By.xpath(emailId)).sendKeys("vjksh@gmail.com");
    }

    public static void enter_contactNumber() throws InterruptedException{
        Thread.sleep(2000);
        driver.findElement(By.xpath(phoneNumber)).sendKeys("9999498591");

    }

    public static void click_submitButton() throws InterruptedException{
        Thread.sleep(2000);
        driver.findElement(By.xpath(submitButton)).click();
    }


}
