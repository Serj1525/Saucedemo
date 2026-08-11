package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class ItemPage extends BasePage {

    public ItemPage(WebDriver driver) {
        super(driver);
    }

    public String getNameItem() {
        return driver.findElement(By.cssSelector(DATA_TEST_PATTERN.formatted("inventory-item-name"))).getText();
    }
    public String getNameItemImage() {
        return driver.findElement(By.cssSelector(CLASS_PATTERN.formatted("inventory_details_img"))).getAttribute("src");
    }
    public void backToProductsPage() {
        driver.findElement(By.cssSelector(DATA_TEST_PATTERN.formatted("back-to-products"))).click();
    }

}
