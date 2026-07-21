package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class FrameExamples {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/frame.xhtml;jsessionid=node01tgmkd1uz0fvwj5ewmxg5qf7j18819862.node0");


        driver.switchTo().frame(0);
        WebElement iframe1 = driver.findElement(By.id("Click"));
        iframe1.click();

        String text = iframe1.getText();
        System.out.println(text);

        driver.switchTo().defaultContent();

        driver.switchTo().frame(2);
        driver.switchTo().frame("frame2");
        WebElement iframe2 = driver.findElement(By.id("Click"));
        iframe2.click();

        driver.switchTo().defaultContent();

        List<WebElement> total_iframe = driver.findElements(By.tagName("iframe"));
        System.out.println(total_iframe.size());

        driver.close();
    }
}
