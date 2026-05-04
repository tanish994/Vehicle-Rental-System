package com.vehicle.rental;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class VehicleManager {


    public void addVehicle() {

        try {
            Connection con = DBConnection.getConnection();

            // SQL Insert Query
            String query = "INSERT INTO vehicles (vehicle_name, vehicle_type, vehicle_number, rent_per_day, status) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            // Testing data
            pst.setString(1, "Honda City");
            pst.setString(2, "Car");
            pst.setString(3, "UP15AB1234");
            pst.setDouble(4, 1500);
            pst.setString(5, "Available");

            // Query execute 
            pst.executeUpdate();
            System.out.println("Vehicle Added Successfully");
        } catch (Exception e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    // Main method testing ke liye
    public static void main(String[] args) {
        VehicleManager obj = new VehicleManager();
        obj.addVehicle();
    }
}