import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class ActionsClass {
    // first I want to open the browser and navigate to the website
    // then I want to use the actions class to perform some actions on the website like hover
    public static void main(String[] args) {
        /*WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/hovers");
        driver.manage().window().maximize();

        // Here I can use the actions class to perform some actions on the website like hover
        //First I have to declare an object and pass the driver to it

        Actions eslam = new Actions(driver);
        eslam.moveToElement(driver.findElement(By.xpath("//div[@class='figure'][1]"))).build().perform();
        System.out.println(driver.findElement(By.xpath("(//div[@class='figcaption']/h5[1])")).getText());
        List<WebElement> buttons = driver.findElements(By.xpath("//div[@class='figure']"));
        for(int i=0 ; i< buttons.size() ; i++){
            eslam.moveToElement(buttons.get(i)).build().perform();
        }
*/
        WebDriver driver1 = new ChromeDriver();
        driver1.get("https://demoqa.com/browser-windows");
        driver1.manage().window().maximize();
        Actions eslam = new Actions(driver1);

        // I want to click for the new tab button

        eslam.moveToElement(driver1.findElement(By.id("tabButton"))).click().build().perform();

        // Then I want to move to the new tab and print the text in it

        Set<String> windows =driver1.getWindowHandles(); //[PARENT , CHILD]

        // Then you have to iterate over them
        Iterator <String> iterator = windows.iterator();
        String parentWindow = iterator.next();
        String childWindow = iterator.next();
        driver1.switchTo().window(childWindow);
        // Here I successfully switched to the new tab

        System.out.println(driver1.findElement(By.id("sampleHeading")).getText());
        driver1.close();

        // then moving to the main window again
        driver1.switchTo().window(parentWindow);
        driver1.findElement(By.cssSelector("button[class='mt-4 btn btn-primary']")).click();
        Set<String> windows2 =driver1.getWindowHandles(); //[PARENT , CHILD2]
        for(String window : windows2){
            if(!window.equals(parentWindow)){
                driver1.switchTo().window(window);
                System.out.println(driver1.findElement(By.id("sampleHeading")).getText());
                driver1.close();
            }
        }




    }



}
