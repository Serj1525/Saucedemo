package tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertTrue;
import static org.testng.AssertJUnit.assertEquals;
import static user.UserFactory.withAdminPermission;

@Epic("Интернет магазин")
@Feature("Страница товаров")
@Owner("Недотестировщиков Недотестировщик Недотестировщикович omgthisguyisamazing@gmail.com")
public class ProductsTest extends BaseTest {
    //region Тестовые данные
    List<String> goodsList = List.of("Sauce Labs Bolt T-Shirt", "Sauce Labs Bike Light", "Sauce Labs Fleece Jacket");
    //endregion

    //region Тесты
    @Test(priority = 1, description = "Проверка добавления товаров")
    public void checkGoodsAdded() {
        System.out.println("ProductsTest.checkGoodsAdded running in thread: " + Thread.currentThread().getId());
        loginPage.open();
        loginPage.login(withAdminPermission());
        productsPage.pageIsOpen();
        productsPage.addToCart(2);

        for (String goodName : goodsList) {
            productsPage.addToCart(goodName);
        }
        assertEquals("2", productsPage.checkCounterValue());
        assertTrue(productsPage.checkCounterColor().contains("226, 35, 26"));
    }
    //endregion
}
