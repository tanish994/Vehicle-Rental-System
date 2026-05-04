package com.vehicle.rental;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustomerManager {

    
    public void addCustomer() {

        try {
            
            Connection con = DBConnection.getConnection();

            
            String query = "INSERT INTO customers (customer_name, contact_number, address, id_proof) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            // Testing Data
            pst.setString(1, "Rahul Sharma");
            pst.setString(2, "9876543210");
            pst.setString(3, "Delhi");
            pst.setString(4, "Aadhar Card");

            // Query execute
            pst.executeUpdate();
            System.out.println("Customer Added Successfully");
        } catch (Exception e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    
    public static void main(String[] args) {
        CustomerManager obj = new CustomerManager();
        obj.addCustomer();
    }
}