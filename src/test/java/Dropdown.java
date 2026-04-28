import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        // Here I want to select the option from the dropdown using select class
        // First I have to declare an object from the select class and pass the dropdown element to it
        // but before I have to locate the element of the dropdown and pass it to the select class
        WebElement dropdownElement = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
        Select dropdown = new Select(dropdownElement);
        dropdown.selectByIndex(3);
        System.out.println(dropdown.getFirstSelectedOption().getText());

        driver.findElement(By.id("divpaxinfo")).click();
        // Here I want to select 5 adults from the dropdown
        int i = 1;
        while (i<5){
            driver.findElement(By.id("hrefIncAdt")).click();
            i++;
        }
            driver.findElement(By.id("btnclosepaxoption")).click();
            System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

    }
}
