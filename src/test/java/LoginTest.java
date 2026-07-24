import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class LoginTest {
    @Test
    public void zipCode4digits(){
        WebDriver browser = new ChromeDriver();
        //browser.get("https://www.saucedemo.com/");
        browser.get("https://www.sharelane.com/cgi-bin/register.py/");
        browser.findElement(By.xpath("//*[@name='zip_code']")).sendKeys("3456");
        browser.findElement(By.cssSelector("[value='Continue']")).click();
        boolean isErrorDisplayed = browser.findElement(By.cssSelector(".error_message")).isDisplayed();
        String errorMessage = browser.findElement(By.cssSelector(".error_message")).getText();

        assertTrue(isErrorDisplayed);
        assertEquals(errorMessage,"Oops, error on page. ZIP code should have 5 digits");

        browser.quit();
    }

    @Test
    public void zipCode5digits(){
        WebDriver browser = new ChromeDriver();
        browser.get("https://www.sharelane.com/cgi-bin/register.py/");
        browser.findElement(By.xpath("//*[@name='zip_code']")).sendKeys("12345");
        browser.findElement(By.cssSelector("[value='Continue']")).click();
        browser.findElement(By.cssSelector("[value='Register']")).isDisplayed();

        browser.quit();
    }

}
