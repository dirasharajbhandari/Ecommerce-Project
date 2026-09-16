package Ecommerce.ecommerce;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EcommerceSeleniumTests {

    @Test
    void openWebsite()
    {
        WebDriver driver = new ChromeDriver();

        //home page
        driver.get("http://localhost:8081/ecommerce");
        System.out.println(driver.getTitle());
        driver.quit();
    }
}
