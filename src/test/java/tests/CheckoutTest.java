package tests;

import enums.ErrorMessage;
import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import user.User;
import user.UserFactory;

import static enums.ErrorMessage.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static user.UserFactory.*;

@Epic("Интернет магазин")
@Feature("Страница данных доставки")
@Owner("Недотестировщиков Недотестировщик Недотестировщикович omgthisguyisamazing@gmail.com")
public class CheckoutTest extends BaseTest {
    //region Тесты
    @Story("Удачное заполнение данных")
    @Test(description = "Проверка полностью заполненных полей")
    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Проверка полностью заполненных полей")
    public void correctCheckout() {
        System.out.println("LoginTest.correctLogin running in thread: " + Thread.currentThread().getId());
        loginPage.open();
        loginPage.login(withAdminPermission());
        productsPage.addToCart(2);
        productsPage.switchToCart();
        cartPage.switchToChekout();
        checkoutPage.login(withCorrectID());
        assertTrue(overviewPage.pageIsOpen());
    }

    @Test(dataProvider = "checkoutData", description = "Негативные сценарии заполнения данных")
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Негативные сценарии заполнения данных")
    @Severity(SeverityLevel.CRITICAL)
    public void negativeCheckout(User user, ErrorMessage errorMessage) {
        loginPage.open();
        loginPage.login(withAdminPermission());
        productsPage.addToCart(2);
        productsPage.switchToCart();
        cartPage.switchToChekout();
        checkoutPage.login(user);
        assertEquals(checkoutPage.getErrorMessage(), errorMessage.getDisplayError());
        assertTrue(checkoutPage.isErrorDisplayed());
    }

    @DataProvider()
    public Object[][] checkoutData() {
        return new Object[][]{
                {UserFactory.withEmptyFirstName(), FIRST_NAME_ERROR},
                {UserFactory.withEmptyLastName(), LAST_NAME_ERROR},
                {UserFactory.withEmptyPostalCode(), POSTAL_CODE_ERROR}
        };
    }
    //endregion
}
