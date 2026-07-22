package SeleniumExceptionExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SessionNotCreatedExceptionExample
{
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("http://www.google.com");
        WebElement searchbox = driver.findElement(By.id("qa")); //if we close the browser when its not loaded fully,we will get this exception
        searchbox.sendKeys("Space"+ Keys.ENTER);

        driver.quit();
    }
}
