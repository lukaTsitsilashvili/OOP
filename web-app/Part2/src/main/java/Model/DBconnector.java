package Model;

import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnector {

    private static final String url = "jdbc:mysql://localhost:3306/Products";
    private static final String user = System.getenv().getOrDefault("DB_USER", "root");
    private static final String password = System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException,ClassNotFoundException {
            if (password == null) {
                throw new IllegalStateException(
                    "DB_PASSWORD environment variable is not set. " +
                    "Set it to your local MySQL password before running.");
            }
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, password);
    }
}
