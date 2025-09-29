package Pages;

import Utilities.BrowserDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomePage extends BrowserDriver {



     public static String  hamburgerMenu ="//*[@id='menuToggle']/input";
     public static String signInPortalLink= "//li[text()='Sign In Portal']";
     public static String onlineProductsLink = "//li[text()='Online Products']";

     public static void click_HamburgerMenu() throws InterruptedException{
          Thread.sleep(2000);
          WebDriverManager.chromedriver().setup();
          driver = new ChromeDriver();
          driver.get("https://anupdamoda.github.io/AceOnlineShoePortal/index.html");
          driver.findElement(By.xpath(hamburgerMenu)).click();
     }

     public static void click_SignInPortalLink() throws InterruptedException{
          Thread.sleep(2000);
          driver.findElement(By.xpath(signInPortalLink)).click();
     }

     public static void click_onlineProductsLink() throws InterruptedException {
          Thread.sleep(2000);
          driver.findElement(By.xpath(onlineProductsLink)).click();
     }
}
