package tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import org.testng.annotations.Test;

import java.util.List;

import static enums.ErrorMessage.PAGE_TITLE_ERROR;
import static enums.TitleNaming.CART;
import static org.testng.AssertJUnit.*;
import static user.UserFactory.withAdminPermission;

@Epic("Интернет магазин")
@Feature("Корзина товаров")
@Owner("Недотестировщиков Недотестировщик Недотестировщикович omgthisguyisamazing@gmail.com")
public class CartTest extends BaseTest {
    //region Тестовые данные
    List<String> goodsList = List.of("Sauce Labs Bolt T-Shirt", "Sauce Labs Bike Light", "Sauce Labs Fleece Jacket");
    String targetGood = goodsList.get(0);
    //endregion

    //region Тесты
    @Test(priority = 1, description = "Проверка добавления товара в корзину")
    public void checkGoodsAdded() {
        System.out.println("CartTest.checkGoodsAdded running in thread: " + Thread.currentThread().getId());
        loginPage.open();
        loginPage.login(withAdminPermission());
        for (String goodName : goodsList) {
            productsPage.addToCart(goodName);
        }
        productsPage.switchToCart();
        assertEquals(PAGE_TITLE_ERROR.getDisplayError(), productsPage.getNamePage(), CART.getDisplayName());
        assertFalse(cartPage.getProductsNames().isEmpty());
        assertEquals(3, cartPage.getProductsNames().size());
        assertTrue(cartPage.getProductsNames().contains(targetGood));
        assertEquals(cartPage.getProductsNames(), goodsList);
    }
    //endregion
}
