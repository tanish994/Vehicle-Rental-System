package com.vehicle.rental;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookingManager {

    // Booking data database me save karne ka method
    public void addBooking() {

        try {
            
            Connection con = DBConnection.getConnection();

            
            String query = "INSERT INTO bookings (customer_id, vehicle_id, booking_date, return_date, total_rent, booking_status) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            
            pst.setInt(1, 1); // customer_id
            pst.setInt(2, 1); // vehicle_id
            pst.setString(3, "2026-04-29");
            pst.setString(4, "2026-05-02");
            pst.setDouble(5, 4500);
            pst.setString(6, "Booked");

            // Query execute
            pst.executeUpdate();
            System.out.println("Booking Added Successfully");
        } catch (Exception e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    //Main method
    public static void main(String[] args) {
        BookingManager obj = new BookingManager();
        obj.addBooking();
    }
}