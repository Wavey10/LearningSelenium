package SeleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownExample {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/select.xhtml");

        WebElement dropDownAutomation = driver.findElement(By.className("ui-selectonemenu"));

        Select select = new Select(dropDownAutomation);
        select.selectByIndex(1);

        WebElement dropDownCountry = driver.findElement(By.xpath("//div[@id=\"j_idt87:country\"]/div[2]/select/option[4]"));
        dropDownCountry.click();

        WebElement dropDownCities = driver.findElement(By.xpath("//div[@id=\"j_idt87:city\"]/div[2]/select/option[3]"));
        dropDownCities.click();
        
        WebElement dropDownCourses = driver.findElement(By.xpath("//*[@id=\"j_idt87:auto-complete\"]/button"));

        Select select3 = new Select(dropDownCourses);
        select3.selectByIndex(3);


        WebElement dropDownLanguage = driver.findElement(By.id("j_idt87:lang"));
        dropDownLanguage.click();

        Select select4 = new Select(dropDownLanguage);
        select4.selectByIndex(1);

        WebElement dropDown = driver.findElement(By.id("j_idt87:value"));
        dropDown.click();

        Select select5 = new Select(dropDown);
        select5.selectByIndex(3);

        driver.close();

    }


}
