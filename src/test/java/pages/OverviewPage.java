package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverviewPage extends BasePage {
    private final By productNameLocator = By.cssSelector(".inventory_item_name");
    private final By cancelButtonLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("cancel"));

    public OverviewPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected By getProductNameLocator() {
        return productNameLocator;
    }

    @Step("Возврат к странице товаров")
    public void backToProductsPage() {
        driver.findElement(cancelButtonLocator).click();
    }
}
