package com.rental;

import java.time.LocalDate;

public class Rental {
    private static int counter = 1;
    private int rentalId;
    private Vehicle vehicle;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalCost;

    public Rental(Vehicle vehicle, Customer customer, int days) {
        this.rentalId = counter++;
        this.vehicle = vehicle;
        this.customer = customer;
        this.startDate = LocalDate.now();
        this.endDate = startDate.plusDays(days);
        this.totalCost = days * vehicle.getRentPerDay();
    }

    public int getRentalId() { return rentalId; }
    public Vehicle getVehicle() { return vehicle; }
    public Customer getCustomer() { return customer; }
    public double getTotalCost() { return totalCost; }

    @Override
    public String toString() {
        return String.format("Rental ID: %d | Vehicle: %s | Customer: %s | From: %s | To: %s | Total: %.2f",
                rentalId, vehicle.getModel(), customer.getName(),
                startDate, endDate, totalCost);
    }
}
