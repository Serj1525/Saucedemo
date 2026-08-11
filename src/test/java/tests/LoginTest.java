package tests;

import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import user.User;
import user.UserFactory;

import java.util.List;

import static enums.TitleNaming.PRODUCTS;
import static org.testng.Assert.*;
import static user.UserFactory.*;

@Epic("Интернет магазин")
@Feature("Авторизация")
@Owner("Недотестировщиков Недотестировщик Недотестировщикович omgthisguyisamazing@gmail.com")
public class LoginTest extends BaseTest {
    //region Тесты
    @Story("Удачная авторизация")
    @Test(description = "Проверка верной авторизации")
    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Проверка верной авторизации")
    public void correctlogin() {
        System.out.println("LoginTest.correctLogin running in thread: " + Thread.currentThread().getId());
        loginPage.open();
        loginPage.login(withAdminPermission());
        assertTrue(productsPage.pageIsOpen());
        assertEquals(productsPage.getNamePage(), PRODUCTS.getDisplayName(), "Name of the page doesn't correspond to the expected");
    }

    @Test(dataProvider = "loginData", dependsOnMethods = "correctlogin", description = "Негативные сценарии авторизации")
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Негативные сценарии авторизации")
    @Severity(SeverityLevel.BLOCKER)
    public void negativeLogin(User user, String expectedErrorMessage) {
        loginPage.open();
        loginPage.login(user);

        assertEquals(loginPage.getErrorMessage(), expectedErrorMessage);
        assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(dataProvider = "specificLoginData", description = "Проверка подозрительных пользователей")
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Проверка подозрительных пользователей")
    @Severity(SeverityLevel.BLOCKER)
    public void specificLoginTests(User user, String expectedErrorMessage) {
        loginPage.open();
        loginPage.login(user);
        List<String> productsNames = productsPage.getProductsNames();
        List<String> productsImages = productsPage.getProductsNameImage();
        org.testng.asserts.SoftAssert softAssert = new org.testng.asserts.SoftAssert();
        for (int i = 0; i < productsNames.size(); i++) {

            String nameCartInProducts = productsNames.get(i);
            String imageCartInProducts = productsImages.get(i);

            productsPage.switchToItem(i);
            String nameCartInCart = itemPage.getNameItem();
            String imageCartInCart = itemPage.getNameItemImage();

            softAssert.assertEquals(nameCartInProducts, nameCartInCart);
            softAssert.assertEquals(imageCartInProducts, imageCartInCart);
            itemPage.backToProductsPage();
        }
        softAssert.assertAll();
    }

    @Test(description = "Проверка глитч пользователя")
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Проверка задержки при авторизации глитч пользователя")
    @Severity(SeverityLevel.BLOCKER)
    public void glitchLoginTests() {
        loginPage.open();
        long startTime = System.currentTimeMillis();
        loginPage.login(UserFactory.withGlitchUser());
        assertTrue(productsPage.pageIsOpen());
        long endTime = System.currentTimeMillis();
        long durationSeconds = (endTime - startTime) / 1000;
        assertTrue(durationSeconds <= 3,
                "Ожидалась задержка не менее 3 сек, но тест прошел за " + durationSeconds + " сек.");
    }
    //endregion

    //region Блоки тестовых данных
    @DataProvider()
    public Object[][] loginData() {
        return new Object[][]{
                {UserFactory.withIncorrectUser(), "Epic sadface: Sorry, this user has been locked out."},
                {UserFactory.withLockedUser(), "Epic sadface: Sorry, this user has been locked out."},
                {UserFactory.withEmptyUser(), "Epic sadface: Username is required"},
                {UserFactory.withLongUser(), "Epic sadface: Username is required"},
                {UserFactory.withIncorrectPassword(), "Epic sadface: Username and password do not match any user in this service"},
                {UserFactory.withEmptyPassword(), "Epic sadface: Password is required"},
                {UserFactory.withLongPassword(), "Epic sadface: Password is required"}
        };
    }

    @DataProvider()
    public Object[][] specificLoginData() {
        return new Object[][]{
                {UserFactory.withProblemUser(), ""},
                {UserFactory.withErrorUser(), ""},
                {UserFactory.withVisualUser(), ""}
        };
    }
    //endregion
}
