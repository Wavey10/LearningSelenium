package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class SampleConfigExample 
{

    WebDriver driver;

    @Test
    public void sampleConfigProgram() throws IOException {

        FileInputStream fileInputStream = new FileInputStream("config.properties");
        Properties properties = new Properties();
        properties.load(fileInputStream);
        String browserValue = properties.getProperty("browser");
        String urlValue = properties.getProperty("url");

        System.out.println("Browser from properties: " + browserValue);
        System.out.println("URL from properties: " + urlValue);

        if(browserValue.equalsIgnoreCase("chrome"))
        {

            driver= new ChromeDriver();
            driver.get(urlValue);

        } else if (browserValue.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();
            driver.get(urlValue);
        }

        driver.quit();
    }
}
