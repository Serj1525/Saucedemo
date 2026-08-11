package tests;

import org.testng.annotations.Test;

import java.util.List;

import static enums.TitleNaming.CART;
import static org.testng.AssertJUnit.*;
import static user.UserFactory.withAdminPermission;

public class CartTest extends BaseTest {
    List<String> goodsList = List.of("Sauce Labs Bolt T-Shirt", "Sauce Labs Bike Light", "Sauce Labs Fleece Jacket");

    @Test(priority = 1, description = "Проверка добавления товаров в корзину")
    public void checkGoodsAdded() {
        System.out.println("CartTest.checkGoodsAdded running in thread: " +Thread.currentThread().getId());
        loginPage.open();
        loginPage.login(withAdminPermission());
        for (String goodName : goodsList) {
            productsPage.addToCart(goodName);
        }
        productsPage.switchToCart();
        assertEquals("Name of the page doesn't correspond to the expected", productsPage.getNamePage(), CART.getDisplayName());
        assertFalse(cartPage.getProductsNames().isEmpty());
        assertEquals(3, cartPage.getProductsNames().size());
        assertTrue(cartPage.getProductsNames().contains("Sauce Labs Fleece Jacket"));
        assertEquals(cartPage.getProductsNames(), goodsList);

    }
}
