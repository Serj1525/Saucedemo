package tests;

import io.qameta.allure.*;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static user.UserFactory.withAdminPermission;
import static user.UserFactory.withCorrectID;

@Epic("Интернет магазин")
@Feature("Страница заказа")
@Owner("Недотестировщиков Недотестировщик Недотестировщикович omgthisguyisamazing@gmail.com")
public class OverviewTest extends BaseTest {
    //region Тесты
    @Test(description = "Проверка совпадении названий выбранных товаров")
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Проверка совпадении названий выбранных товаров на этапе Overview")
    @Severity(SeverityLevel.BLOCKER)
    public void checkItemsInOverview() {
        loginPage.open();
        loginPage.login(withAdminPermission());
        List<String> allProducts = productsPage.getProductsNames();
        List<String> expectedProducts = new ArrayList<>();

        for (int i = 0; i < allProducts.size(); i++) {
            productsPage.addToCart(i);
            expectedProducts.add(allProducts.get(i));
            productsPage.switchToCart();
            cartPage.switchToChekout();
            checkoutPage.login(withCorrectID());
            List<String> productsNamesInOverview = overviewPage.getProductsNames();
            assertEquals(productsNamesInOverview, expectedProducts);
            overviewPage.backToProductsPage();
        }
    }

    @Test(description = "Проверка полного завершения заказа")
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Проверка полного завершения заказа")
    @Severity(SeverityLevel.BLOCKER)
    public void checkOrderCompleted() {
        loginPage.open();
        loginPage.login(withAdminPermission());
        productsPage.addToCart(1);
        productsPage.switchToCart();
        cartPage.switchToChekout();
        checkoutPage.login(withCorrectID());
        assertTrue(completePage.pageIsOpen());
    }
    //endregion
}
