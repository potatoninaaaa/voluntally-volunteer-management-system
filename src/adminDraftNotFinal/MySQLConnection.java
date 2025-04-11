package adminDraftNotFinal;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySQLConnection {
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static final String URL = "jdbc:mysql://localhost:3306/voluntally";

//    public static Connection getConnection(String host) {
//        String url = "jdbc:mysql://" + host + ":3306/voluntallly";
//        try{
//            System.out.println("Connecting to database at: " + url);
//            return DriverManager.getConnection(url, USER, PASSWORD);
//        } catch (Exception e) {
//            System.out.println("Database connection failed.");
//            e.printStackTrace();
//            return null;
//        }
//    }


    public static Connection getConnection() {
        try{
            System.out.println("sumasakses");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Database connection failed.");
            e.printStackTrace();
            return null;
        }
    }
}
