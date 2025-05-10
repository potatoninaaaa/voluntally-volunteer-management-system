package connection;
    
import java.sql.Connection;
import java.sql.DriverManager;
    
public class MySQLConnection {
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static String URL = "jdbc:mysql://localhost:3306/voluntally";
    
    public static void setServerIP(String ip) {
        URL = "jdbc:mysql://" + ip + ":3306/voluntally";
    }
    
    public static Connection getConnection() {
        try{
            System.out.println("Database connected success.");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Database connection failed.");
            e.printStackTrace();
            return null;
        }
    }
}