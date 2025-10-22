package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/TUT_ProblemReports";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Lekisha18";

    // Load the driver and get connection
    public static Connection getConnection() throws SQLException {
        try {
            // Ensure PostgreSQL driver is loaded
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL Driver not found!", e);
        }

        // Return the connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Close the connection safely
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                // Log the exception instead of silently ignoring it
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
