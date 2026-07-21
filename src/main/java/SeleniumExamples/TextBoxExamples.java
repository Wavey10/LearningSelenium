package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import java.awt.*;

public class TextBoxExamples {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/input.xhtml");

        WebElement inputBox = driver.findElement(By.id("j_idt88:name"));
        inputBox.sendKeys("Shams");
        Thread.sleep(1000);
        WebElement appendBox = driver.findElement(By.id("j_idt88:j_idt91"));
        appendBox.sendKeys(" India ");
        Thread.sleep(1000);
        WebElement disabledBox = driver.findElement(By.id("j_idt88:j_idt93"));
        boolean eod = disabledBox.isEnabled();
        System.out.println("Enabled or Disabled:"+eod);
        Thread.sleep(1000);
        WebElement clearBox = driver.findElement(By.id("j_idt88:j_idt95"));
        clearBox.clear();
        Thread.sleep(1000);
        String retrieveValue = driver.findElement(By.id("j_idt88:j_idt97")).getAttribute("value");
        System.out.println("Value is:"+retrieveValue);

        Thread.sleep(1000);

        /*WebElement emailBox =driver.findElement(By.id("j_idt88:j_idt99"));
        emailBox.sendKeys("abcd@gmail.com"+ Keys.TAB);
        emailBox.getLocation();
        Thread.sleep(1000);
        *//*WebElement inputBox2 = driver.findElement(By.id("j_idt88:j_idt101"));
        inputBox2.sendKeys("Hello!! Welcome to the World");
        Thread.sleep(1000);*//*
        WebElement errorMsg = driver.findElement(By.id("j_idt106:thisform:age"));
        errorMsg.sendKeys(""+Keys.ENTER);

        String actualMsg = errorMsg.getText();
        Thread.sleep(1000);
        System.out.println(actualMsg);

*/

        driver.quit();

    }
}
