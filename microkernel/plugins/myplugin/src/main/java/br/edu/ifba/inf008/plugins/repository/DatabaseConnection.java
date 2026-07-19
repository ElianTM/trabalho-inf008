package br.edu.ifba.inf008.plugins.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mariadb://localhost:3306/ecommerce_inf008";
    private static final String USER = "inf008";
    private static final String PASSWORD = "inf008";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
