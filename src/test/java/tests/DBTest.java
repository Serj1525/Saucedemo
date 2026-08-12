package tests;

import org.testng.annotations.Test;
import utils.DataBaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBTest {

    //region Тесты
    @Test
    public void CheckQuery() throws SQLException {
        try (Connection connection = DataBaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM information_schema.sql_features limit 5");
        ) {
            while (resultSet.next()) {
                System.out.println(resultSet.getString(1));
            }
        }
    }
    //endregion
}
