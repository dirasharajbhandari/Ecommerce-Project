package Ecommerce.ecommerce;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.Driver;

public class HomePageTest {

    @Test
    void openWebsite()
    {
        //1. load the driver
        WebDriver driver = new ChromeDriver();

        //2. now open the login page
        driver.get("http://localhost:8081/ecommerce/login");

        //3. find element and interact with elements
        driver.findElement(By.name("email")).sendKeys("dirasharajbhandari@gmail.com");
        driver.findElement(By.name("password")).sendKeys("1234");

        //4 . click the login button
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        //5. close
        driver.quit();




    }
}
