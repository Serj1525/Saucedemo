package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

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
    @Step("Добавление товара: {goodsName}")
    public void addToCart(final String goodsName) {
        By goods = By.xpath(ADD_TO_CARD.formatted(goodsName));
        driver.findElement(goods).click();
    }
    @Step("Добавление товара по индексу: {goodsIndex}")
    public void addToCart(int goodsIndex) {
        driver.findElements(By.cssSelector(".inventory_item")).get(goodsIndex)
                .findElement(By.cssSelector("button")).click();
    }

    @Step("Проверка номера добавленного товара")
    public String checkCounterValue() {
        return driver.findElement(counter).getText();
    }

    @Step("Проверка цвета окна добавления товара")
    public String checkCounterColor() {
        return driver.findElement(counter).getCssValue("background");
    }

    @Step("Переход в корзину")
    public void switchToCart() {
        driver.findElement(cartLink).click();
    }
    public void switchToItem(int index) {
        int xpathIndex = index + 1;
        driver.findElement(By.xpath("(//*[@data-test='inventory-item-name'])[" + xpathIndex + "]")).click();
    }
    public ArrayList<String> getProductsNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".inventory_item_name")));
        List<WebElement> allProductsNames = driver.findElements(By.cssSelector(".inventory_item_name"));
        ArrayList<String> names = new ArrayList<>();

        for (WebElement productBlock : allProductsNames) {
            names.add(productBlock.getText());
        }
        return names;
    }
    public ArrayList<String> getProductsNameImage() {
        By imgSelector = By.cssSelector(".inventory_item_img img");

        wait.until(ExpectedConditions.visibilityOfElementLocated(imgSelector));
        List<WebElement> allProductsImages = driver.findElements(imgSelector);
        ArrayList<String> imagesSrcs = new ArrayList<>();
        for (WebElement productBlock : allProductsImages) {
            imagesSrcs.add(productBlock.getAttribute("src"));
        }

        return imagesSrcs;
    }
}
