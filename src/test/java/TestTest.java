import static org.testng.Assert.assertEquals;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
@Ignore("Временный опытный тест")
public class TestTest {
    public String toString(int number) {
        if (number % 3 == 0 && number % 5 == 0) {
            return "А";
        } else if (number % 3 == 0) {
            return "Е";
        } else if (number % 5 == 0) {
            return "У";
        } else {
            return "П";
        }
    }

    @Test
    public void checknumbernegative() {
        String actualResult = toString(-1);
        assertEquals(actualResult, "П");
    }

    @Test
    public void checknumberzero() {
        String actualResult = toString(0);
        assertEquals(actualResult, "А");
    }

    @Test
    public void checknumberone() {
        String actualResult = toString(1);
        assertEquals(actualResult, "П");
    }

    @Test
    public void checknumbermultiple3() {
        String actualResult = toString(3);
        assertEquals(actualResult, "Е");
    }

    @Test
    public void checknumbermultiple5() {
        String actualResult = toString(5);
        assertEquals(actualResult, "У");
    }

    @Test
    public void checknumbermultiple3and5() {
        String actualResult = toString(15);
        assertEquals(actualResult, "А");
    }
      /*
    @Test
    public void zipCode4digits(){
        driver.get("https://www.sharelane.com/cgi-bin/register.py/");
        driver.findElement(By.xpath("//*[@name='zip_code']")).sendKeys("3456");
        driver.findElement(By.cssSelector("[value='Continue']")).click();
        boolean isErrorDisplayed = driver.findElement(By.cssSelector(".error_message")).isDisplayed();
        String errorMessage = driver.findElement(By.cssSelector(".error_message")).getText();
        assertTrue(isErrorDisplayed);
        assertEquals(errorMessage,"Oops, error on page. ZIP code should have 5 digits");
    }
    @Test
    public void zipCode5digits(){
        driver.get("https://www.sharelane.com/cgi-bin/register.py/");
        driver.findElement(By.xpath("//*[@name='zip_code']")).sendKeys("12345");
        driver.findElement(By.cssSelector("[value='Continue']")).click();
        driver.findElement(By.cssSelector("[value='Register']")).isDisplayed();
    }
     */
}