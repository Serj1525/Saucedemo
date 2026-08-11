package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

public class LoginPage extends BasePage {
    //region Локаторы
    private final By loginInput = By.cssSelector(ID_PATTERN.formatted("user-name"));
    private final By passwordInput = By.cssSelector(ID_PATTERN.formatted("password"));
    private final By loginBtn = By.cssSelector(DATA_TEST_PATTERN.formatted("login-button"));
    private final By errorData = By.cssSelector(DATA_TEST_PATTERN.formatted("error"));
    //endregion

    //region Конструкторы
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    //endregion

    //region Методы
    @Step("Открытие браузера")
    public void open() {
        driver.get(BASE_URL);
    }

    @Step("Авторизация пользователя логин - {user.login}, пароль - {user.password}")
    public void login(User user) {
        driver.findElement(loginInput).sendKeys(user.getLogin());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(loginBtn).click();
    }

    @Step("Проверка отображения об ошибке")
    public boolean isErrorDisplayed() {
        return driver.findElement(errorData).isDisplayed();
    }

    @Step("Проверка текста сообщения об ошибке")
    public String getErrorMessage() {
        return driver.findElement(errorData).getText();
    }
    //endregion
}
