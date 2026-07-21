package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalendarExample
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://jqueryui.com/datepicker/");

        Thread.sleep(2000);
        driver.switchTo().frame(0);
        WebElement dateSelection = driver.findElement(By.xpath("//input[@id='datepicker']"));
        //dateSelection.sendKeys("08/10/2026"+ Keys.ENTER);

        dateSelection.click();

        WebElement nextBtn = driver.findElement(By.xpath("//span[text()='Next']"));
        nextBtn.click();

        WebElement date = driver.findElement(By.xpath("//a[text()='10']"));
        date.click();


        Thread.sleep(2000);
        driver.quit();
    }
}
