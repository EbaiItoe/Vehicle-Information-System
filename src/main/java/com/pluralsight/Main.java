package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Create Car
            Car car = new Car("Toyota", "Camry", 2020);
            car.setNumberOfDoors(4);
            car.setFuelType("Petrol");

            // Create Motorcycle
            Motorcycle moto = new Motorcycle("Honda", "CBR600", 2019);
            moto.setNumberOfWheels(2);
            moto.setMotorcycleType("Sport");

            // Create Truck
            Truck truck = new Truck("Volvo", "FH16", 2021);
            truck.setCargoCapacity(18.5);
            truck.setTransmissionType("Automatic");

            // Display details
            System.out.println("\n--- Vehicle Information ---");
            car.displayDetails();
            moto.displayDetails();
            truck.displayDetails();

        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
