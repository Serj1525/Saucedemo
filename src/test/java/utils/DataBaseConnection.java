package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnection {
    private static final String DB_URL = PropertyReader.getProperty("saucedemo.dburl");
    private static final String DB_USER = PropertyReader.getProperty("saucedemo.dbuser");
    private static final String DB_PASSWORD = PropertyReader.getProperty("saucedemo.dbpassword");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}
