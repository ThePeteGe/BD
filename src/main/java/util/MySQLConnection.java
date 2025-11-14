package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySQLConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/gimnasio";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Error conectando a MySQL: " + e.getMessage());
            return null;
        }
    }
}
