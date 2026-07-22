package SeleniumExceptionExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementClickInterceptedExample
{
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/shree/OneDrive/Documents/Selenium/doc.html");

        driver.findElement(By.id("btn")).click();

        driver.quit();
    }
}
