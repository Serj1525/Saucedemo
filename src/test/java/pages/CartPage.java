package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {
    //region Локаторы и Шаблоны
    private final By productNameLocator = By.cssSelector(".inventory_item_name");
    private final By checkoutButtonLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("checkout"));

    //endregion

    //region Конструкторы и Геттеры
    public CartPage(WebDriver driver) {
        super(driver);
    }

    //endregion

    //region Методы
    public ArrayList<String> getProductsNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productNameLocator));
        List<WebElement> allProductsNames = driver.findElements(productNameLocator);
        ArrayList<String> names = new ArrayList<>();

        for (WebElement productBlock : allProductsNames) {
            names.add(productBlock.getText());
        }
        return names;
    }

    public void switchToChekout() {
        driver.findElement(checkoutButtonLocator).click();
    }
    //endregion
}
