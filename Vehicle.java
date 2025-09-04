package com.rental;

public class Vehicle {
    private String id;
    private String model;
    private String type;
    private double rentPerDay;
    private boolean isAvailable;

    public Vehicle(String id, String model, String type, double rentPerDay) {
        this.id = id;
        this.model = model;
        this.type = type;
        this.rentPerDay = rentPerDay;
        this.isAvailable = true;  // default: available
    }

    // Getters and setters
    public String getId() { return id; }
    public String getModel() { return model; }
    public String getType() { return type; }
    public double getRentPerDay() { return rentPerDay; }
    public boolean isAvailable() { return isAvailable; }

    public void setAvailable(boolean available) { this.isAvailable = available; }

    @Override
    public String toString() {
        return String.format("ID: %s | Model: %s | Type: %s | Rent: %.2f | Available: %s",
                id, model, type, rentPerDay, isAvailable ? "Yes" : "No");
    }
}
