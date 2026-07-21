package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

public class FileDownloadExample
{
    public static void main(String[] args) throws  InterruptedException
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/upload-download.php");

        WebElement downloadbtn = driver.findElement(By.id("downloadButton"));
        downloadbtn.click();

        Thread.sleep(2000);

        File filelocation = new File("C:\\Users\\shree\\Downloads");

        File[] totalfiles = filelocation.listFiles();

        for (File file: totalfiles)
        {
            if(file.getName().equals("sampleFile.jpeg"))
            {
                System.out.println("File is downloaded");
                break;
            }
        }

        driver.quit();
    }
}
