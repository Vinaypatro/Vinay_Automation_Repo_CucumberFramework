package Pages;

import Utilities.BrowserDriver;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class GeneralViewPage extends BrowserDriver {

    public static String formalShoesExpandIcon = "//i[1]";
    public static String sportShoesExpandIcon = "//i[2]";
    public static String sneakersExpandIcon = "//i[3]";
    public static String formalShoesName = "//tbody/tr/td[1]";

    public static void click_formalShoesExpandIcon() throws InterruptedException {
      Thread.sleep(2000);
      driver.findElement(By.xpath(formalShoesExpandIcon)).click();
    }

    public static void click_sportShoesExpandIcon() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(By.xpath(sportShoesExpandIcon)).click();
    }

    public static void click_sneakersExpandIcon() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(By.xpath(sneakersExpandIcon)).click();
    }

    public static void getFormalShoesNames(){
        List<WebElement> elements = driver.findElements(By.xpath(formalShoesName));
        List<String> shoeName = new ArrayList<String>();
        for(WebElement name: elements){
            shoeName.add(name.getText());
        }
        System.out.println(shoeName);
    }
}
