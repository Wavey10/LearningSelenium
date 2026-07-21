package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImageExamples {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/broken_images");

        WebElement brokenImg = driver.findElement(By.xpath("//*[@id=\"content\"]/div/img[1]"));


        if(brokenImg.getAttribute("naturalWidth").equals("0"))
        {
            System.out.println("The image is broken");
        }
        else {
            System.out.println("The image is not broken");
        }

        driver.quit();
    }
}
