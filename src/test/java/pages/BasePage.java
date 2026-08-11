package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.PropertyReader;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class BasePage {
    //region Локаторы и Шаблоны
    public static final String BASE_URL = PropertyReader.getProperty("saucedemo.url");
    public static final String DATA_TEST_PATTERN = "[data-test*='%s']";
    public static final String TEXT_LOCATOR_PATTERN = "[text()=='%s']";
    public static final String CLASS_PATTERN = "[class='%s']";
    public static final String ID_PATTERN = "[id='%s']";

    protected final By pageName = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    //endregion

    //region Конструкторы и Геттеры
    WebDriver driver;
    WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }
    //endregion

    //region Методы
    protected By getProductNameLocator() {
        throw new UnsupportedOperationException("Локатор не определен");
    }

    @Step("Проверка открытия страницы {pageName}")
    public boolean pageIsOpen() {
        return driver.findElement(pageName).isDisplayed();
    }

    @Step("Получение списка названий товаров")
    public ArrayList<String> getProductsNames() {
        By locator = getProductNameLocator();
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        List<WebElement> allProductsNames = driver.findElements(locator);
        ArrayList<String> names = new ArrayList<>();

        for (WebElement productBlock : allProductsNames) {
            names.add(productBlock.getText());
        }
        return names;
    }
    //endregion
}
