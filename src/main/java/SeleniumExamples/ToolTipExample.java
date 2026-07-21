package SeleniumExamples;

import org.openqa.selenium.AcceptedW3CCapabilityKeys;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToolTipExample
{
    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/tooltip/");

        driver.switchTo().frame(0);
        WebElement name = driver.findElement(By.id("age"));
        String text = name.getAttribute("title");

        System.out.println(text);

        driver.close();


    }
}
