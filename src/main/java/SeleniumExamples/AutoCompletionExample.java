package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class AutoCompletionExample
{
    public static void main(String[] args) throws InterruptedException
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/autocomplete/");


        driver.switchTo().frame(0);
        WebElement input = driver.findElement(By.id("tags"));
        input.sendKeys("J");

        Thread.sleep(1000);
        List<WebElement> lists = driver.findElements(By.xpath("//*[@id='ui-id-1']/li"));

        for(WebElement element : lists)
        {
            if(element.getText().equals("Java"))
            {
                System.out.println("Selecting:"+ element.getText());
                element.click();
                break;
            }
        }
        driver.quit();
    }
}
