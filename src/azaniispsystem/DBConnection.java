package azaniispsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DBConnection {

    
    private static final String URL = "jdbc:mysql://localhost:3306/azani_isp_db?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "878582148"; // Default is empty for XAMPP/WAMP

    /**
     * Establishes and returns a active Connection object to MySQL database.
     */
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish Connection
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, 
                "MySQL JDBC Driver Not Found! Make sure you added mysql-connector-j.jar to Libraries.\nError: " + e.getMessage(), 
                "Driver Error", 
                JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Failed to connect to MySQL database! Check if MySQL server is running.\nError: " + e.getMessage(), 
                "Database Connection Error", 
                JOptionPane.ERROR_MESSAGE);
        }
        return conn;
    }

    /**
     * Test utility method to verify database connectivity.
     */
    public static void main(String[] args) {
        Connection testConn = DBConnection.getConnection();
        if (testConn != null) {
            System.out.println("Successfully connected to azani_isp_db database!");
            try {
                testConn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}