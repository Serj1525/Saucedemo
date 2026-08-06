package tests;

import org.testng.annotations.Test;
import user.UserFactory;

import static org.testng.Assert.*;
import static user.UserFactory.*;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Проверка верной авторизации")
    public void correctlogin() {
        loginPage.open();
        loginPage.login(UserFactory.withAdminPermission());
        assertTrue(productsPage.pageIsOpen());
        assertEquals(productsPage.getNamePage(), "Products", "Name of the page doesn't correspond to the expected");
    }

    @Test(priority = 5, enabled = false, dependsOnMethods = "correctlogin", description = "Проверка ввода некорректного логина")
    public void incorrectlogin() {
        loginPage.open();
        loginPage.login(withIncorrectUser());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
        assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(priority = 4, invocationCount = 5, description = "Проверка ввода логина заблокированного пользователя")
    public void lockedUserLogin() {
        loginPage.open();
        loginPage.login(withLockedUser());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
        assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(priority = 3, invocationCount = 5, description = "Проверка ввода пустого поля логина")
    public void emptyUserLogin() {
        loginPage.open();
        loginPage.login(withEmptyUser());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
        assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(priority = 2, description = "Проверка ввода пустого поля пароля")
    public void emptyPasswordLogin() {
        loginPage.open();
        loginPage.login(withEmptyPassword());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required");
        assertTrue(loginPage.isErrorDisplayed());
    }
}
