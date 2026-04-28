import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.Iterator;
import java.util.Set;

public class Assignment {

    public static void main(String[] args) {
      /*  WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(By.cssSelector("a[href='/windows']"))).click().build().perform();
        (driver.findElement(By.xpath("//a[@href='/windows/new']"))).click();
       Set<String> window = driver.getWindowHandles(); //[parent , child]
        Iterator<String> iterator = window.iterator(); //[ To access them]
        String parentWindow = iterator.next();
        String childWindow = iterator.next();
        driver.switchTo().window(childWindow);
        System.out.println(driver.findElement(By.cssSelector(".example")).getText());
        driver.switchTo().window(parentWindow);
        System.out.println(driver.findElement(By.cssSelector(".example")).getText());
    }

       */
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//a[@href='/nested_frames']")).click();

        // Then I want to switch to the frame that contains the text in the middle and print it out
        // But first I want to know how many frames are there in the page

        System.out.println(driver.findElements(By.tagName("iframe")).size());
        driver.switchTo().frame("frame-middle");
        System.out.println(driver.findElement(By.id("content")).getText());


    }

}