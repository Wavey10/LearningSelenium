package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropExample
{
    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/drag.xhtml");

        //Drag And Drop at a Target
        WebElement drag = driver.findElement(By.id("form:drag"));
        WebElement drop = driver.findElement(By.id("form:drop"));

        Actions actions = new Actions(driver);
        //actions.clickAndHold(drag).moveToElement(drop).release(drop).build().perform();
        actions.dragAndDrop(drag,drop).perform();

        //Drag and no target to Drop..so just using position
        WebElement From = driver.findElement(By.id("form:conpnl"));
        actions.dragAndDropBy(From,50,90).perform();

        driver.close();
    }
}
