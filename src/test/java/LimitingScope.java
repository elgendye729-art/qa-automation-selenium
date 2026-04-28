import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.Driver;

public class LimitingScope {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.who.int/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
        // Here I want to minimize the scope of webelement to only the footer of the website

        WebElement tag = driver.findElement(By.id("Footer_TD9F2A204001_Col00"));
        WebElement coloumnTag = tag.findElement(By.xpath("//li[@class='sf-accordion-footer__panel'][3]"));
        System.out.println(coloumnTag.findElements(By.tagName("a")).size());

        // Then I want to click all the links in that coloumn

        for(int i=0 ; i<coloumnTag.findElements(By.tagName("a")).size() ; i++){
            String clickbutton = Keys.chord(Keys.CONTROL, Keys.ENTER);
            coloumnTag.findElements(By.tagName("a")).get(i).sendKeys(clickbutton);
        }

    }
}
