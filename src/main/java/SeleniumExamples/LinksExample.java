package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class LinksExample {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/link.xhtml");

        WebElement dashboardLink = driver.findElement(By.linkText("Go to Dashboard"));
        dashboardLink.click();

        driver.navigate().back();

        WebElement destination = driver.findElement(By.partialLinkText("Find the URL"));
        String destloc = destination.getAttribute("href");

        System.out.println("This link is going to:"+destloc);

        WebElement brokenLink =driver.findElement(By.linkText("Broken?"));
        brokenLink.click();
        String textTitle = driver.getTitle();
        System.out.println("THe title of the page is:"+textTitle);

        if(textTitle.contains("404"))
        {
            System.out.println("The link is broken");
        }

        driver.navigate().back();

        WebElement dashboardLink1 = driver.findElement(By.linkText("Go to Dashboard"));
        dashboardLink1.click();

        driver.navigate().back();

        WebElement linksInThePage = driver.findElement(By.partialLinkText("links in this page?"));
        linksInThePage.click();

        List<WebElement> totalLinksInThePage = driver.findElements(By.tagName("a"));
        int size  = totalLinksInThePage.size();

        System.out.println("Total links in the page is :"+size);

        driver.navigate().back();

        WebElement linksInTheLayout = driver.findElement(By.partialLinkText("links in this layout?"));
        linksInTheLayout.click();

        List<WebElement> totalLinksInTheLayout = driver.findElements(By.tagName("a"));
        int size1 = totalLinksInThePage.size();

        System.out.println("Total links in the page is :"+size1);

        driver.quit();
    }
}
