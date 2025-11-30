package com.example.util;

import java.sql.*;

public class DBUtil {
    private static final String JDBC_URL = "jdbc:h2:mem:studentdb;DB_CLOSE_DELAY=-1";

    static {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS students (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(255), " +
                    "age INT)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, "root", "root");
    }
}
