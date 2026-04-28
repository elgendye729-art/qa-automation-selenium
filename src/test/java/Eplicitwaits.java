import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Eplicitwaits {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        driver.manage().window().maximize();

        driver.findElement(By.cssSelector("input[name='username']")).sendKeys("rahulshettyacademy");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Learning@830$3mK2");
        WebElement userRadio = driver.findElement(By.xpath("//input[@name='radio' and @value='user']"));
        userRadio.click();

        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='okayBtn']"))).click();
        // Here we have a static dropdown radio button
        WebElement dropdownElement = driver.findElement(By.cssSelector("select[data-style='btn-info']"));
        Select dropdown = new Select(dropdownElement);
        dropdown.getFirstSelectedOption();

        driver.findElement(By.xpath("//input[@type='checkbox']")).click();
        driver.findElement(By.name("signin")).click();


    }
}
