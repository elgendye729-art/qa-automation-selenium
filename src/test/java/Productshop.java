import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Productshop {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get(" https://www.saucedemo.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("secret_sauce");
        driver.findElement(By.cssSelector("input[class='submit-button btn_action']")).click();
        // I want to add the first product to the cart
        // I cannot check the add to cart button as it might change to remove after I click on it so I will check for the product title and then click on the add to cart button
        // then I have to iterate over the products to find my match and then click on the add to cart button
        // I can also make a list of the products and then iterate over it to find my match and then click on the add to cart button
        int j = 0;

        String[] products = {"Sauce Labs Backpack", "Sauce Labs Bike Light", "Sauce Labs Bolt T-Shirt"};
        List<WebElement> productTitle = driver.findElements(By.className("inventory_item_name"));
        for (int i = 0; i < productTitle.size(); i++) {
            // I want to print out all the products
            String names = productTitle.get(i).getText();
            System.out.println(names);

            // Here I can change the array to array of list where I can use contains method.
            // Changing makes it more generic and dynamic espicaly if you dont know the number of products you want to add to the cart

            List productsList = Arrays.asList(products);

            if (productsList.contains(names)) {
                // add count to make sure I click on the right add to cart button
                j++;
                // I want to click on the add to cart button
                driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
                if(j==3){
                    break;
                }
            }

        }
        // I want to click on the cart icon
        /*driver.findElement(By.className("shopping_cart_link")).click();
        // I want to check if the product is added to the cart
        String productIncart = driver.findElement(By.cssSelector(".inventory_item_name")).getText();
        if (productIncart.contains("Sauce Labs Backpack")) {
            driver.findElement(By.name("checkout")).click();
        }
        // I want to fill the checkout information
        driver.findElement(By.cssSelector("input[placeholder='First Name']")).sendKeys("Eslam");
        driver.findElement(By.name("lastName")).sendKeys("Test");
        driver.findElement(By.xpath("//input[@placeholder='Zip/Postal Code']")).sendKeys("12345");
        driver.findElement(By.cssSelector("submit-button btn btn_primary cart_button btn_action")).click();
*/
    }





}
