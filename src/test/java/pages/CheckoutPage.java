package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

public class CheckoutPage extends BasePage {
    //region Локаторы и Шаблоны
    private final By firstNameInput = By.cssSelector(ID_PATTERN.formatted("first-name"));
    private final By lastNameInput = By.cssSelector(ID_PATTERN.formatted("last-name"));
    private final By postalCodeInput = By.cssSelector(ID_PATTERN.formatted("postal-code"));
    private final By continueBtn = By.cssSelector(DATA_TEST_PATTERN.formatted("continue"));
    private final By errorData = By.cssSelector(DATA_TEST_PATTERN.formatted("error"));
    //endregion

    //region Конструкторы
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }
    //endregion

    //region Методы
    @Step("Авторизация пользователя логин - {user.login}, пароль - {user.password}")
    public void login(User user) {
        driver.findElement(firstNameInput).sendKeys(user.getFirst_name());
        driver.findElement(lastNameInput).sendKeys(user.getLast_name());
        driver.findElement(postalCodeInput).sendKeys(user.getPostal_code());
        driver.findElement(continueBtn).click();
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
