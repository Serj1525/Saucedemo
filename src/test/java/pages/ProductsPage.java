package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    private static final String ADD_TO_CARD = "//*[text()='%s']/ancestor::div[@class='inventory_item']//button";
    private final By counter = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));
    private final By cartLink = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-link"));
    private final By addToCartBtn = By.cssSelector("[data-test*='add-to-cart']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getNamePage() {
        return driver.findElement(pageName).getText();
    }

    public void addToCart(final String goodsName) {
        By goods = By.xpath(ADD_TO_CARD.formatted(goodsName));
        driver.findElement(goods).click();
    }

    public void addToCart(int goodsIndex) {
        driver.findElements(addToCartBtn).get(goodsIndex).click();
    }

    public String checkCounterValue() {
        return driver.findElement(counter).getText();
    }

    public String checkCounterColor() {
        return driver.findElement(counter).getCssValue("background");
    }

    public void switchToCart() {
        driver.findElement(cartLink).click();
    }
}
