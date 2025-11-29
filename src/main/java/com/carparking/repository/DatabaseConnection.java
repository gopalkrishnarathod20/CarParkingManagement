// package com.carparking.repository;

// import java.sql.Connection;
// import java.sql.DriverManager;
// import java.sql.SQLException;

// public class DatabaseConnection {
//     private static final String DB_URL;
//     private static Connection connection;

//     static {
//         String supabaseUrl = System.getenv("VITE_SUPABASE_URL");
//         if (supabaseUrl == null) {
//             throw new RuntimeException("VITE_SUPABASE_URL environment variable not set");
//         }

//         String host = supabaseUrl.replace("https://", "")
//                                  .replace("http://", "");
//         DB_URL = "jdbc:postgresql://db." + host + ":5432/postgres";
//     }

//     public static Connection getConnection() throws SQLException {
//         if (connection == null || connection.isClosed()) {
//             var anonKey = System.getenv("VITE_SUPABASE_ANON_KEY");
//             if (anonKey == null) {
//                 throw new SQLException("VITE_SUPABASE_ANON_KEY environment variable not set");
//             }
//             connection = DriverManager.getConnection(DB_URL, "postgres", anonKey);
//         }
//         return connection;
//     }

//     public static void closeConnection() {
//         try {
//             if (connection != null && !connection.isClosed()) {
//                 connection.close();
//             }
//         } catch (SQLException e) {
//             System.err.println("Error closing database connection: " + e.getMessage());
//         }
//     }
// }

package com.carparking.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Local PostgreSQL configuration
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/car_parking"; 
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "your_password_here";  // <-- CHANGE THIS

    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
        }
    }
}
