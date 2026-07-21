package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ParallelTesting
{
    @Test
    public void openGoogle() throws InterruptedException {
       // System.setProperty("webdriver.chrome.driver","C:\\Users\\shree\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.com");
        System.out.println("Google : " + Thread.currentThread().getName());

        Thread.sleep(5000);

        System.out.println("Google Completed");
        driver.quit();

    }

    @Test
    public void openBing() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.bing.com");

        System.out.println("Bing : " + Thread.currentThread().getName());

        Thread.sleep(5000);

        System.out.println("Bing Completed");
        driver.quit();
    }


}
