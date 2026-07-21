package SeleniumExamples;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.awt.*;

public class ButtonExamples {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/button.xhtml");

        WebElement btn_click = driver.findElement(By.id("j_idt88:j_idt90"));
        btn_click.click();

        driver.navigate().back();
        WebElement btn_disabled = driver.findElement(By.name("j_idt88:j_idt92"));
        boolean ed = btn_disabled.isEnabled();
        System.out.println(ed);

        WebElement btn_position = driver.findElement(By.name("j_idt88:j_idt94"));
        System.out.println(btn_position.getLocation());

        WebElement btn_save_clr = driver.findElement(By.name("j_idt88:j_idt96"));
        System.out.println(btn_save_clr.getCssValue("background-color"));

        WebElement btn_hw = driver.findElement(By.id("j_idt88:j_idt98"));
        Dimension size = btn_hw.getSize();

        int height = size.getHeight();
        int width = size.getWidth();

        System.out.println("Height and width of a button is:"+height+"&"+width);

        WebElement btn_clr_change = driver.findElement(By.id("j_idt88:j_idt100"));
        String initial_clr = btn_clr_change.getCssValue("background-color");

        System.out.println("Initial color:"+initial_clr);

        Actions actions = new Actions(driver);
        actions.moveToElement(btn_clr_change).perform();

        // Get hover color
        String hoverColor = btn_clr_change.getCssValue("background-color");
        System.out.println("Hover Color:"+hoverColor);


        WebElement btn_image = driver.findElement(By.id("j_idt88:j_idt102:imageBtn"));
        btn_image.click();

        WebElement bodyArea = driver.findElement(By.tagName("body"));
        bodyArea.click();

        //rounded btns
        // Locate the container that holds the rounded buttons
        WebElement roundedSection = driver.findElement(By.xpath("//div[@class=\"grid button-demo\"]/div[2]/div[4]"));

// Find buttons only inside that section
        List<WebElement> roundedButtons = roundedSection.findElements(By.tagName("button"));

        System.out.println("Rounded buttons count: " + roundedButtons.size());

        Thread.sleep(1000);
        driver.close();

    }
}
