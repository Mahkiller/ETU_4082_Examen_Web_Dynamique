package model;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    private static String url =
        "jdbc:mysql://localhost:3306/ordinateur";

    private static String user = "root";
    private static String password = "sixty five";

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                url,
                user,
                password
            );

        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}