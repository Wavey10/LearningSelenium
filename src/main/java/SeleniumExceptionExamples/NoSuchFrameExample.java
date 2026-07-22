package SeleniumExceptionExamples;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NoSuchFrameExample
{
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/frame.xhtml");

        driver.switchTo().frame(5);

        driver.quit();
    }
}
