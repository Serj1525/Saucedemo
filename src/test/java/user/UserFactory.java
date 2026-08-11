package user;

import utils.PropertyReader;

public class UserFactory {
    //region Данные авторизации
    public static User withAdminPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.user"),
                PropertyReader.getProperty("saucedemo.password"), "", "", "");
    }

    public static User withIncorrectUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.incorrect_user"),
                PropertyReader.getProperty("saucedemo.password"), "", "", "");
    }

    public static User withLockedUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.locked_user"),
                PropertyReader.getProperty("saucedemo.password"), "", "", "");
    }

    public static User withEmptyUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.empty_user"),
                PropertyReader.getProperty("saucedemo.password"), "", "", "");
    }

    public static User withLongUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.long_user"),
                PropertyReader.getProperty("saucedemo.password"), "", "", "");
    }

    public static User withIncorrectPassword() {
        return new User(
                PropertyReader.getProperty("saucedemo.user"),
                PropertyReader.getProperty("saucedemo.incorrect_password"), "", "", "");
    }

    public static User withEmptyPassword() {
        return new User(
                PropertyReader.getProperty("saucedemo.user"),
                PropertyReader.getProperty("saucedemo.empty_password"), "", "", "");
    }

    public static User withLongPassword() {
        return new User(
                PropertyReader.getProperty("saucedemo.user"),
                PropertyReader.getProperty("saucedemo.long_password"), "", "", "");
    }

    public static User withProblemUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.problem_user"),
                PropertyReader.getProperty("saucedemo.password"), "", "", "");
    }

    public static User withGlitchUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.performance_glitch_user"),
                PropertyReader.getProperty("saucedemo.password"), "", "", "");
    }

    public static User withErrorUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.error_user"),
                PropertyReader.getProperty("saucedemo.password"), "", "", "");
    }

    public static User withVisualUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.visual_user"),
                PropertyReader.getProperty("saucedemo.password"), "", "", "");
    }
    //endregion

    //region Данные доставки
    public static User withCorrectID() {
        return new User("", "",
                PropertyReader.getProperty("saucedemo.first_name"),
                PropertyReader.getProperty("saucedemo.last_name"),
                PropertyReader.getProperty("saucedemo.postal_code"));
    }

    public static User withEmptyFirstName() {
        return new User("", "",
                PropertyReader.getProperty("saucedemo.empty_first_name"),
                PropertyReader.getProperty("saucedemo.last_name"),
                PropertyReader.getProperty("saucedemo.postal_code"));
    }

    public static User withEmptyLastName() {
        return new User("", "",
                PropertyReader.getProperty("saucedemo.first_name"),
                PropertyReader.getProperty("saucedemo.empty_last_name"),
                PropertyReader.getProperty("saucedemo.postal_code"));
    }

    public static User withEmptyPostalCode() {
        return new User("", "",
                PropertyReader.getProperty("saucedemo.first_name"),
                PropertyReader.getProperty("saucedemo.last_name"),
                PropertyReader.getProperty("saucedemo.empty_postal_code"));
    }
    //endregion
}
