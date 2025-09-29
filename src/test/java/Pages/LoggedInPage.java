package Pages;

import Utilities.BrowserDriver;
import org.junit.Assert;
import org.openqa.selenium.By;

public class LoggedInPage extends BrowserDriver {

    public static String formalShoes = "//h3[text()='Formal Shoes']/parent::center/parent::div";
    public static String sportShoes = "//h3[text()='Sports']/parent::center/parent::div";
    public static String sneakers = "//h3[text()='Sneakers']/parent::center/parent::div";

    public static void formalShoes_isVisible(){
        boolean isvisible = driver.findElement(By.xpath(formalShoes)).isDisplayed();
        Assert.assertTrue("True",isvisible);
    }

    public static void sportShoes_isVisible(){
        boolean isvisible = driver.findElement(By.xpath(sportShoes)).isDisplayed();
        Assert.assertTrue("True",isvisible);
    }

    public static void sneakers_isVisible(){
        boolean isvisible = driver.findElement(By.xpath(sneakers)).isDisplayed();
        Assert.assertTrue("True",isvisible);
    }

}
