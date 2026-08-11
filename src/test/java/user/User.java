package user;

public class User {
    //region Атрибуты
    private final String login;
    private final String password;
    private final String first_name;
    private final String last_name;
    private final String postal_code;
    //endregion

    //region Конструкторы
    public User(String login, String password, String first_name, String last_name, String postal_code) {
        this.login = login;
        this.password = password;
        this.first_name = first_name;
        this.last_name = last_name;
        this.postal_code = postal_code;
    }
    //endregion

    //region Методы
    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getFirst_name() {
        return first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public String getPostal_code() {
        return postal_code;
    }
    //endregion
}
