package tests;

import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import user.User;
import user.UserFactory;

import static enums.TitleNaming.PRODUCTS;
import static org.testng.Assert.*;
import static user.UserFactory.*;

@Epic("Интернет магазин")
@Feature("Авторизация")
@Owner("Недотестировщиков Недотестировщик Недотестировщикович omgthisguyisamazing@gmail.com")
public class LoginTest extends BaseTest {
    @Story("Удачная авторизация")
    @Test(priority = 1, description = "Проверка верной авторизации")
    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("Saucedemo")
    @Issue("Sauceflat")
    @Description("Проверка афигенной аффторизации")
    public void correctlogin() {
        System.out.println("LoginTest.correctLogin running in thread: " +Thread.currentThread().getId());
        loginPage.open();
        loginPage.login(withAdminPermission());
        assertTrue(productsPage.pageIsOpen());
        assertEquals(productsPage.getNamePage(), PRODUCTS.getDisplayName(), "Name of the page doesn't correspond to the expected");
    }

    @Story("Фиговая авторизация")
    @Severity(SeverityLevel.BLOCKER)
    @Test(priority = 5, enabled = true, dependsOnMethods = "correctlogin", description = "Проверка ввода некорректного логина")
    public void incorrectlogin() {
        System.out.println("LoginTest.incorrectLogin running in thread: " +Thread.currentThread().getId());
        loginPage.open();
        loginPage.login(withIncorrectUser());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
        assertTrue(loginPage.isErrorDisplayed());
    }

    @Severity(SeverityLevel.BLOCKER)
    @Test(priority = 4, invocationCount = 5,dependsOnMethods = "incorrectlogin", description = "Проверка ввода логина заблокированного пользователя")
    public void lockedUserLogin() {
        loginPage.open();
        loginPage.login(withLockedUser());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Sorry, this user has been locked out.");
        assertTrue(loginPage.isErrorDisplayed());
    }

    @Severity(SeverityLevel.BLOCKER)
    @Test(priority = 3, invocationCount = 5,dependsOnMethods = "incorrectlogin", description = "Проверка ввода пустого поля логина")
    public void emptyUserLogin() {
        loginPage.open();
        loginPage.login(withEmptyUser());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
        assertTrue(loginPage.isErrorDisplayed());
    }

    @Severity(SeverityLevel.BLOCKER)
    @Test(priority = 2,dependsOnMethods = "incorrectlogin", description = "Проверка ввода пустого поля пароля")
    public void emptyPasswordLogin() {
        loginPage.open();
        loginPage.login(withEmptyPassword());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required");
        assertTrue(loginPage.isErrorDisplayed());
    }
    @DataProvider()
    public Object[][] loginData() {
        return new Object[][]{
                {withAdminPermission(), "Epic sadface: Username and password do not match any user in this service"},
                {UserFactory.withLockedUser(), "Epic sadface: Sorry, this user has been locked out."},
                {new User("", "secret_sauce"), "Epic sadface: Username is required"},
                {new User("standard_user", ""), "Epic sadface: Password is required"}
        };
    }
}
