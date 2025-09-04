package com.rental;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RentalManagement rm = new RentalManagement();

        while (true) {
            System.out.println("\n==== Vehicle Rental System ====");
            System.out.println("1. Add vehicle");
            System.out.println("2. Show available vehicles");
            System.out.println("3. Rent vehicle");
            System.out.println("4. Return vehicle");
            System.out.println("5. Show all rentals");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1: rm.addVehicle(sc); break;
                case 2: rm.showAvailableVehicles(); break;
                case 3: rm.rentVehicle(sc); break;
                case 4: rm.returnVehicle(sc); break;
                case 5: rm.showAllRentals(); break;
                case 6: System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}

