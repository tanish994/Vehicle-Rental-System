package com.vehicle.rental;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ReturnManager {

    // Vehicle return process
    public void returnVehicle() {

        try {
            
            Connection con = DBConnection.getConnection();

            // Vehicle status update query
            String query = "UPDATE vehicles SET status = ? WHERE vehicle_id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, "Available");
            pst.setInt(2, 1); // vehicle_id
            pst.executeUpdate();
            System.out.println("Vehicle Returned Successfully");

        } catch (Exception e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ReturnManager obj = new ReturnManager();
        obj.returnVehicle();
    }
}