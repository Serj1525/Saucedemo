package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {
    //region Локаторы
    private static final String ADD_TO_CARD = "//*[text()='%s']/ancestor::div[@class='inventory_item']//button";
    private final By counter = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));
    private final By cartLink = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-link"));
    private final By productCardLocator = By.cssSelector(".inventory_item");
    private final By buttonLocator = By.cssSelector("button");
    private final By productNameLocator = By.cssSelector(".inventory_item_name");
    private final By productImageLocator = By.cssSelector(".inventory_item_img img");
    private static final String ITEM_BY_INDEX_XPATH = "(//*[@data-test='inventory-item-name'])[%d]";
    //endregion

    //region Конструкторы
    public ProductsPage(WebDriver driver) {
        super(driver);
    }
    //endregion

    //region Методы
    @Override
    protected By getProductNameLocator() {
        return productNameLocator;
    }

    @Step("Получение заголовка страницы")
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
        driver.findElements(productCardLocator).get(goodsIndex)
                .findElement(buttonLocator).click();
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

    @Step("Переход в карточку товара, по индексу: {index}")
    public void switchToItem(int index) {
        int xpathIndex = index + 1;
        By itemLocator = By.xpath(ITEM_BY_INDEX_XPATH.formatted(xpathIndex));
        wait.until(ExpectedConditions.elementToBeClickable(itemLocator)).click();
    }

    @Step("Получение списка названий изображений товаров")
    public ArrayList<String> getProductsNameImage() {
        By imgSelector = productImageLocator;

        wait.until(ExpectedConditions.visibilityOfElementLocated(imgSelector));
        List<WebElement> allProductsImages = driver.findElements(imgSelector);
        ArrayList<String> imagesSrcs = new ArrayList<>();
        for (WebElement productBlock : allProductsImages) {
            imagesSrcs.add(productBlock.getAttribute("src"));
        }
        return imagesSrcs;
    }
    //endregion
}
