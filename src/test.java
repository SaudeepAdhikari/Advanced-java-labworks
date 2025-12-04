import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;

public class test {
    public static void main(String[] args) {

        // Database details
        String url = "jdbc:mysql://localhost:3306/adv_java"; // your database name
        String user = "root";  // default MySQL user
        String pass = "";      // empty password

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Attempt connection
            Connection con = DriverManager.getConnection(url, user, pass);

            System.out.println("✅ Connected to MySQL Database Successfully!");

            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("❌ JDBC Driver not found");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed");
            e.printStackTrace();
        }
    }
}
