package SeleniumExceptionExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementReferenceExample
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.navigate().to("http://www.google.com");
        WebElement searchbox = driver.findElement(By.name("q")); //element not in webpage
        searchbox.sendKeys("Hollow space"+ Keys.ENTER);

        //Thread.sleep(10000);
        //WebElement searchbox1= driver.findElement(By.name("q"));
        searchbox.clear();
        driver.quit();
    }
}
