package SeleniumExceptionExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import javax.print.CancelablePrintJob;

public class InvalidElementStateExample
{
    public static void main(String[] args) {


        /*WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/shree/OneDrive/Documents/Selenium/doc1.html");

        driver.findElement(By.id("textID")).click();
        driver.quit();*/

       WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/input.xhtml");

        WebElement textbox = driver.findElement(By.id("j_idt88:name")); // this textbox is disabled and ElementNotIntercableException is thrown as it is a subclass of this exception
        textbox.sendKeys("abc");

        driver.quit();
    }
}
