package tests;

import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import user.User;
import user.UserFactory;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static user.UserFactory.*;

public class CheckoutTest extends BaseTest {
    @Story("Удачное запонение данных")
    @Test(description = "Проверка полностью заполненных полей")
    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Проверка полностью заполненных полей")
    public void correctCheckout() {
        System.out.println("LoginTest.correctLogin running in thread: " +Thread.currentThread().getId());
        loginPage.open();
        loginPage.login(withAdminPermission());
        productsPage.addToCart(2);
        productsPage.switchToCart();
        cartPage.switchToChekout();
        checkoutPage.login(withCorrectID());
        assertTrue(overviewPage.pageIsOpen());
    }

    @Test(dataProvider = "checkoutData", description = "Негативные сценарии запонения данных")
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Проверка не совсем афигенного заполнения")
    @Severity(SeverityLevel.CRITICAL)
    public void negativeCheckout(User user, String expectedErrorMessage) {
        loginPage.open();
        loginPage.login(withAdminPermission());
        productsPage.addToCart(2);
        productsPage.switchToCart();
        cartPage.switchToChekout();
        checkoutPage.login(user);
        assertEquals(checkoutPage.getErrorMessage(), expectedErrorMessage);
        assertTrue(checkoutPage.isErrorDisplayed());
    }
    @DataProvider()
    public Object[][] checkoutData() {
        return new Object[][]{
                {UserFactory.withEmptyFirstName(), "Error: First Name is required"},
                {UserFactory.withEmptyLastName(), "Error: Last Name is required"},
                {UserFactory.withEmptyPostalCode(), "Error: Postal Code is required"}
        };
    }
}
