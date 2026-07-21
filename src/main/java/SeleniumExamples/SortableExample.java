package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class SortableExample
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/sortable/");

        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));

        List<WebElement> elements = driver.findElements(By.xpath("//*[@id='sortable']/li"));

        WebElement dragItem7From = elements.get(6);
        WebElement dest1To = elements.get(0);

       /* WebElement dragItem1 = elements.get(1);
        WebElement dragdest = elements.get(6);*/


        Thread.sleep(3000);

        Actions actions = new Actions(driver);
       // actions.moveToElement(dragItem1,1000,1000).perform();
        actions.clickAndHold(dragItem7From).moveToElement(dest1To).release(dest1To).perform();
      //  actions.clickAndHold(dragItem1).moveToElement(dragdest).release(dragdest).perform();


        Thread.sleep(3000);
        driver.quit();
    }
}
