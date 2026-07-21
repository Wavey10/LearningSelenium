package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class SuiteExample
{

    WebDriver driver;
    long startTime;

    @BeforeSuite
    public void launchBrowser()
    {
        //System.setProperty("webdriver.chrome.driver","C:\\Users\\shree\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
        driver = new ChromeDriver();
        startTime = System.currentTimeMillis();
    }

    @AfterSuite
    public  void closeBrowser()
    {
        driver.quit();
        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;
        System.out.println( totalTime +" of Timetaken");
    }



    @Test
    public void open_google()
    {
        System.out.println("Open google");
        driver.get("htpp://www.google.com");
    }

    @Test
    public void open_bing()
    {
        System.out.println("Open bing");
        driver.get("http://www.bing.com");
    }

    @Test
    public void open_yahoo()
    {
        System.out.println("Open yahoo");
        driver.get("http://www.yahoo.com");
    }
}
