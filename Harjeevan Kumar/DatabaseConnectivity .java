import java.sql.*;

public class DatabaseConnectivity {
    public static void main(String[] args) {
        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "password");
            System.out.println("Database Connected Successfully!");
  // Close Connection
            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
