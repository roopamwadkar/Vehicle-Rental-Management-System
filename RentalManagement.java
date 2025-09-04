package com.rental;

import java.util.*;

public class RentalManagement {
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    public void addVehicle(Scanner sc) {
        System.out.print("Enter vehicle ID: ");
        String id = sc.nextLine();
        System.out.print("Enter model: ");
        String model = sc.nextLine();
        System.out.print("Enter type (Car/Bike/etc): ");
        String type = sc.nextLine();
        System.out.print("Enter rent per day: ");
        double rent = sc.nextDouble(); sc.nextLine();

        vehicles.add(new Vehicle(id, model, type, rent));
        System.out.println("Vehicle added successfully.");
    }

    public void showAvailableVehicles() {
        System.out.println("\n--- Available Vehicles ---");
        for (Vehicle v : vehicles) {
            if (v.isAvailable())
                System.out.println(v);
        }
    }

    public void rentVehicle(Scanner sc) {
        System.out.print("Enter customer ID: ");
        String custId = sc.nextLine();
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();
        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(custId, name, phone);
        customers.add(customer);

        System.out.print("Enter vehicle ID to rent: ");
        String vehicleId = sc.nextLine();

        Vehicle vehicleToRent = null;
        for (Vehicle v : vehicles) {
            if (v.getId().equals(vehicleId) && v.isAvailable()) {
                vehicleToRent = v;
                break;
            }
        }

        if (vehicleToRent == null) {
            System.out.println("Vehicle not found or not available.");
            return;
        }

        System.out.print("Enter number of days: ");
        int days = sc.nextInt(); sc.nextLine();

        vehicleToRent.setAvailable(false);
        Rental rental = new Rental(vehicleToRent, customer, days);
        rentals.add(rental);
        System.out.println("Vehicle rented successfully!");
        System.out.println(rental);
    }

    public void returnVehicle(Scanner sc) {
        System.out.print("Enter rental ID to return: ");
        int rentalId = sc.nextInt(); sc.nextLine();

        Rental rentalToReturn = null;
        for (Rental r : rentals) {
            if (r.getRentalId() == rentalId) {
                rentalToReturn = r;
                break;
            }
        }

        if (rentalToReturn == null) {
            System.out.println("Rental ID not found.");
            return;
        }

        rentalToReturn.getVehicle().setAvailable(true);
        System.out.println("Vehicle returned successfully!");
    }

    // Optional: view all rentals
    public void showAllRentals() {
        System.out.println("\n--- All Rentals ---");
        for (Rental r : rentals) {
            System.out.println(r);
        }
    }
}
