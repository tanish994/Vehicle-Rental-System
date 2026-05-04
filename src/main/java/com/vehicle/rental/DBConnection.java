package com.vehicle.rental;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // Database connection method
    public static Connection getConnection() {

        Connection con = null;

        try {
            
            Class.forName("org.sqlite.JDBC");

           
            con = DriverManager.getConnection("jdbc:sqlite:lib/vehicle_rental.db");

           
            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
           
            System.out.println("Connection Error: " + e.getMessage());
        }

        return con;
    }

    
    public static void main(String[] args) {
        getConnection();
    }
}