package Ecommerce.ecommerce;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdminLoginTest {

    @Test
    void openWebsite()
    {
        //1.load the driver
        WebDriver driver = new ChromeDriver();

        //2. now open the admin login page url
//        driver.get("http://localhost:8081/ecommerce/adminlogin");
        driver.navigate().to("http://localhost:8081/ecommerce/adminlogin");

        //3 . find the element and interact
        driver.findElement(By.name("adminemail")).sendKeys("dirasharajbhandari@gmail.com");
        driver.findElement(By.name("adminpassword")).sendKeys("1234");

        //4.click button login for admin
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        //5. quit
        driver.quit();
    }
}
