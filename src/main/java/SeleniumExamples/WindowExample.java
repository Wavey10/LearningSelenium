package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowExample {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/window.xhtml;jsessionid=node013wkhs7onmyj415u953bcblfr816150470.node0#");

        String primaryWindow = driver.getWindowHandle(); //getting current window handle

        //click open button and confirm new window opens
        WebElement  confirmNewWindow = driver.findElement(By.xpath("//*[@id=\"j_idt88:new\"]"));
        confirmNewWindow.click();

         Set<String> handles = driver.getWindowHandles(); //getting all open window handles

        for(String string1 : handles)
        {
            driver.switchTo().window(string1);
        }

        System.out.println("New window is present");

        //entering email value in the new window

        WebElement email = driver.findElement(By.name("email"));
        email.sendKeys("abc@gmail.com");
        driver.close(); // closing the new window

        Thread.sleep(1000);

        driver.switchTo().window(primaryWindow); // switching back to old window - parent window

        WebElement noOfOpenedWindows = driver.findElement(By.name("j_idt88:j_idt91"));
        noOfOpenedWindows.click();

        int count = driver.getWindowHandles().size();
        System.out.println("Total window count:"+count);//getting count of all open window handles

        driver.switchTo().window(primaryWindow); // switching back to old window - parent window

        WebElement closeAllWindowsBtn = driver.findElement(By.name("j_idt88:j_idt93"));
        closeAllWindowsBtn.click();

        Set<String> allHandles = driver.getWindowHandles(); //getting all open window handles

        for(String windowhandles : allHandles)
        {
            if(!windowhandles.equals(primaryWindow))
            {
                driver.switchTo().window(windowhandles);
                driver.close();
            }

        }
        System.out.println("All window closed except primary window");

        Thread.sleep(2000);

        driver.quit();

    }
}
