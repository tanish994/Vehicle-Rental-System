package com.vehicle.rental;

public class RentCalculator {

    // Rent calculate method
    public void calculateRent() {

        int numberOfDays = 3;
        double rentPerDay = 1500;

        double totalRent = numberOfDays * rentPerDay;

        System.out.println("Total Rent = " + totalRent);
    }

    public static void main(String[] args) {
        RentCalculator obj = new RentCalculator();
        obj.calculateRent();
    }
}