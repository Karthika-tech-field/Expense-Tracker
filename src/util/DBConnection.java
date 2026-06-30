package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java - Database Connection Utility
 * 
 * This class provides a JDBC connection to the MySQL database.
 * 
 * HOW JDBC WORKS (Beginner Explanation):
 * 1. Load the MySQL driver (tells Java which database to use)
 * 2. Create a connection using URL, username, and password
 * 3. Use this connection to run SQL queries
 * 4. Always close the connection when done
 * 
 * SETUP: Before running, make sure:
 *   - MySQL is running on localhost port 3306
 *   - Database 'expense_tracker' exists (run the SQL file first)
 *   - MySQL Connector/J JAR is in your project's lib folder
 */
public class DBConnection {

    // ============================================================
    // Database Configuration - Change these if needed
    // ============================================================
    private static final String DB_URL      = "jdbc:mysql://localhost:3306/expense_tracker";
    private static final String DB_USER     = "root";        // Your MySQL username
    private static final String DB_PASSWORD = "2005";        // Your MySQL password
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver"; // MySQL 8.x driver

    /**
     * Returns a connection to the MySQL database.
     * 
     * Usage example:
     *   Connection conn = DBConnection.getConnection();
     *   // use conn to run queries
     *   conn.close(); // always close when done
     * 
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Step 1: Load the MySQL JDBC driver class into memory
            Class.forName(JDBC_DRIVER);

            // Step 2: Create and return the database connection
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

        } catch (ClassNotFoundException e) {
            // This error means the MySQL JAR file is missing
            System.err.println("ERROR: MySQL JDBC Driver not found!");
            System.err.println("Add mysql-connector-java.jar to your project's WebContent/WEB-INF/lib folder.");
            throw new SQLException("MySQL driver not found: " + e.getMessage());
        }
    }

    /**
     * Safely closes a database connection.
     * Ignores null connections (safe to call even if connection failed).
     * 
     * @param conn the Connection to close
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Warning: Could not close DB connection: " + e.getMessage());
            }
        }
    }
}
