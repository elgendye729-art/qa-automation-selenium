package elementLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.Driver;

public class elements {
    // I want first to use an object from webdriver class to open the browser and navigate to the facebook website
    // Then I want to use implicit wait to wait for the element to be visible
    // Then I will use findelement techniques to find the element I want to interact with it

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.xpath("//button[@class='radius']")).click();
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        driver.manage().window().maximize();
        WebElement checkbox1  = driver.findElement(By.xpath("//form/input[1]"));
        if(!checkbox1 .isSelected()){
            checkbox1 .click();
        }
        WebElement checkbox2 = driver.findElement(By.xpath("//form/input[2]"));
        if(checkbox2.isSelected()){
            System.out.println("checkbox2 is selected");
            checkbox2.click();
        }
    }
}
