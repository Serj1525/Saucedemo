package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By loginInput = By.cssSelector(ID_PATTERN.formatted("user-name"));
    private final By passwordInput = By.cssSelector(ID_PATTERN.formatted("password"));
    private final By loginBtn = By.cssSelector(DATA_TEST_PATTERN.formatted("login-button"));
    private final By errorData = By.cssSelector(DATA_TEST_PATTERN.formatted("error"));

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public void login(final String userName, final String password) {
        driver.findElement(loginInput).sendKeys(userName);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginBtn).click();
    }

    public boolean isErrorDisplayed() {
        return driver.findElement(errorData).isDisplayed();
    }

    public String getErrorMessage() {
        return driver.findElement(errorData).getText();
    }
}
