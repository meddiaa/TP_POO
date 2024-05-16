
package com.example.tp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;





public class ConnexionBdd { // just a comment
    private static final String DB_NAME = "TP_POO";
    private static final String DB_USER = "oussama";
    private static final String DB_PASS = "projet2cp";
    private static final String URL = "jdbc:mysql://localhost:3306/" + DB_NAME;

    static {
        try {
            // Load the MySQL JDBC driver during class initialization
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Failed to load MySQL JDBC driver: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        Connection dbLink = null;

        try {
            // Establish the database connection
            dbLink = DriverManager.getConnection(URL, DB_USER, DB_PASS);
        } catch (SQLException e) {
            System.err.println("Failed to connect to the database in connecion: " + e.getMessage());
            e.printStackTrace();
        }

        return dbLink;
    }

}
