package SeleniumExamples;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class SelectableExamples
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        //driver.get("https://www.leafground.com/list.xhtml");
        driver.get("https://jqueryui.com/selectable/");


       // List<WebElement> element = driver.findElements(By.xpath("//*[@class=\"ui-g-12 ui-md-10\"]/ul/li"));

        driver.switchTo().frame(0);
        List<WebElement> element = driver.findElements(By.xpath("//*[@id='selectable']/li"));
        System.out.println(element.size());

        Actions actions1 = new Actions(driver);
        /*actions1.keyDown(Keys.CONTROL).
                click(element.get(0)).
                click(element.get(1)).
                click(element.get(2)).perform();
*/


        actions1.clickAndHold(element.get(0)).clickAndHold(element.get(1)).perform();


        driver.quit();

    }
}
