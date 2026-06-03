import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/payroll_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "5432";

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connected to Database!");
            return conn;
        } catch (SQLException e) {
            System.out.println("❌ Connection Failed: " + e.getMessage());
            return null;
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver not found: " + e.getMessage());
            return null;
        }
    }
}