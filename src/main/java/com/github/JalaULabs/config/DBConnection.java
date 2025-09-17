package com.github.JalaULabs.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton class to manage the database connection.
 * It ensures only one connection instance is created.
 */
public class DBConnection {

    // Database connection details
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/hospital_db?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "app_user";
    private static final String PASS = "JalaULabs123";

    private static DBConnection instance = null;
    private Connection connection;

    /**
     * Private constructor to prevent direct instantiation.
     */
    private DBConnection() {
        try {
            // Register the JDBC driver
            Class.forName(JDBC_DRIVER);
            // Establish the connection
            this.connection = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Successfully connected to the database!");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Make sure it's in your classpath.");
        } catch (SQLException e) {
            System.err.println("Connection failed. Check your database URL, user, and password.");
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println("Message: " + e.getMessage());
        }
    }

    /**
     * Gets the single instance of the DBConnection class.
     * @return The singleton instance of DBConnection.
     */
    public static DBConnection getInstance() {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    /**
     * Gets the active database connection.
     * @return The Connection object.
     */
    public Connection getConnection() {
        return connection;
    }

    /**
     * Closes the database connection.
     */
    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                System.err.println("Error closing the database connection.");
                System.err.println("Message: " + e.getMessage());
            }
        }
    }
}
