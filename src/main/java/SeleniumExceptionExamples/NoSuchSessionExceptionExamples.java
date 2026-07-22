package SeleniumExceptionExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NoSuchSessionExceptionExamples
{
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.navigate().to("http://www.google.com");
        WebElement searchbox = driver.findElement(By.name("q")); //element not in webpage
        searchbox.sendKeys("Space"+ Keys.ENTER);

        driver.quit();
       searchbox.click();
    }
}
