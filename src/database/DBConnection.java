package database;

import java.sql.*;

public class DBConnection {
    
    String url = "jdbc:postgresql://localhost:5432/gaming";
    String user = "postgres";
    String password = "postgres";
    
    public Connection getConnection(){
        Connection connection = null;
        
        //Load Driver
        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded successfully");
        } catch(ClassNotFoundException cnfe){
            System.out.println("Driver loading Failed: " +cnfe.getMessage());
        }
        
        // Establish Connection
        try {
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Database connected successfully");
        } catch(SQLException sqlee) {
            System.out.println("Connection failed: " + sqlee.getMessage());
        }
        return connection;
        
    }
}
