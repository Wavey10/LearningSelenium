package SeleniumExceptionExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UnhandledAlertExample
{
    public static void main(String[] args)  {


        WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/alert.xhtml;jsessionid=node0c13nkbfup2dn1y0oapi7fjvpd2473.node0");

        WebElement element = driver.findElement(By.name("j_idt88:j_idt91"));
        element.click();

        WebElement element1 = driver.findElement(By.name("j_idt88:j_idt93"));
        element1.click();

        driver.quit();

    }
}
