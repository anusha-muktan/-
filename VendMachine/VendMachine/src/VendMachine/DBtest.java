package VendMachine;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBtest {

    private static final String URL = "jdbc:mysql://localhost:3306/vendingmachine?serverTimezone=Asia/Tokyo"; 
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}