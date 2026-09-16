package Ecommerce.ecommerce;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.nio.file.Path;

public class ProductTest {
    @Test
    void openWebsite()
    {
        //1.load the website
        WebDriver driver = new ChromeDriver();

        //2.open the browser with url
        driver.get("http://localhost:8081/ecommerce/product");

        //3.find the element and interact
        driver.findElement(By.name("category_id")).sendKeys("1");
        driver.findElement(By.name("product_name")).sendKeys("laptop");
        driver.findElement(By.name("product_price")).sendKeys("1000");
        driver.findElement(By.name("product_description")).sendKeys("High performance laptop");
        driver.findElement(By.name("product_stock")).sendKeys("10");

        //this is the way to send the image for testing
        String image = new File("src/test/resources/laptop.jpg").getAbsolutePath();

        driver.findElement(By.name("image")).sendKeys(image);

        //click the button
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        //end the test
        driver.quit();

    }
}
