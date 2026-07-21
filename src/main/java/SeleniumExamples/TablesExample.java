package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TablesExample
{
    public static void main(String[] args)
    {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");

        List<WebElement> noOfColumns = driver.findElements(By.tagName("th"));
        int columnsCount = noOfColumns.size();

        System.out.println("The number of Columns is:"+columnsCount);

        List<WebElement> noOfRows = driver.findElements(By.tagName("tr"));
        int rowsCount = noOfRows.size();

        System.out.println("The number of Rows are:"+rowsCount);

        WebElement getAge = driver.findElement(By.xpath("//td[text()='Cantrell']//following::td[1]"));
        String getText = getAge.getText();

        System.out.println("The Age is:"+getText);

        List<WebElement> colList = driver.findElements(By.xpath("//td[3]"));

        List<Integer> totalValues = new ArrayList<Integer>();

        for(WebElement element : colList)
        {
            String indvValue = element.getText();
            totalValues.add(Integer.parseInt(indvValue));
        }

        System.out.println("Final list:"+totalValues);

        int smallValue = Collections.min(totalValues);

        WebElement sal = driver.findElement(By.xpath("//td[text()='29']//following::td[2]"));
        String saltext = sal.getText();

        System.out.println("The salary of the person with the lowest age is:"+saltext);


        driver.quit();


    }
}
