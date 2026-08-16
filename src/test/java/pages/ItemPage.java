package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ItemPage extends BasePage {
    private final By itemNameLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("inventory-item-name"));
    private final By itemImageLocator = By.cssSelector(CLASS_PATTERN.formatted("inventory_details_img"));
    private final By backButtonLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("back-to-products"));

    public ItemPage(WebDriver driver) {
        super(driver);
    }

    @Step("Получение названия товара")
    public String getNameItem() {
        return driver.findElement(itemNameLocator).getText();
    }

    @Step("Получение названия изображения товара")
    public String getNameItemImage() {
        return driver.findElement(itemImageLocator).getAttribute("src");
    }

    @Step("Возврат к странице товаров")
    public void backToProductsPage() {
        driver.findElement(backButtonLocator).click();
    }
}
