package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverviewPage extends BasePage {
    //region Локаторы
    private final By productNameLocator = By.cssSelector(".inventory_item_name");
    private final By cancelButtonLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("cancel"));
    //endregion

    //region Конструкторы
    public OverviewPage(WebDriver driver) {
        super(driver);
    }
    //endregion

    //region Методы
    @Override
    protected By getProductNameLocator() {
        return productNameLocator;
    }

    @Step("Возврат к странице товаров")
    public void backToProductsPage() {
        driver.findElement(cancelButtonLocator).click();
    }
    //endregion
}
