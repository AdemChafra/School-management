package projet_java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DatabaseConnection {
    private static Connection connection;

    public static Connection getConnection() {
        connection = null;
            try {
                connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/projet_java?useSSL=false", 
                    "root", 
                    "xxxx"
                );
            } catch (SQLException e) {
                System.err.println("Error connecting to the database: " + e.getMessage());
            }
        return connection;
    }
}
