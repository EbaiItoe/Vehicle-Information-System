package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // --- Car input ---
            System.out.print("Enter car make: ");
            String carMake = scanner.nextLine();
            System.out.print("Enter car model: ");
            String carModel = scanner.nextLine();
            System.out.print("Enter car year: ");
            int carYear = scanner.nextInt();
            System.out.print("Enter number of doors: ");
            int doors = scanner.nextInt();
            scanner.nextLine(); // consume newline
            System.out.print("Enter fuel type: ");
            String fuelType = scanner.nextLine();

            Car car = new Car(carMake, carModel, carYear);
            car.setNumberOfDoors(doors);
            car.setFuelType(fuelType);

            // --- Motorcycle input ---
            System.out.print("\nEnter motorcycle make: ");
            String motoMake = scanner.nextLine();
            System.out.print("Enter motorcycle model: ");
            String motoModel = scanner.nextLine();
            System.out.print("Enter motorcycle year: ");
            int motoYear = scanner.nextInt();
            System.out.print("Enter number of wheels: ");
            int wheels = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter motorcycle type: ");
            String motoType = scanner.nextLine();

            Motorcycle moto = new Motorcycle(motoMake, motoModel, motoYear);
            moto.setNumberOfWheels(wheels);
            moto.setMotorcycleType(motoType);

            // --- Truck input ---
            System.out.print("\nEnter truck make: ");
            String truckMake = scanner.nextLine();
            System.out.print("Enter truck model: ");
            String truckModel = scanner.nextLine();
            System.out.print("Enter truck year: ");
            int truckYear = scanner.nextInt();
            System.out.print("Enter cargo capacity (tons): ");
            double capacity = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Enter transmission type: ");
            String transmission = scanner.nextLine();

            Truck truck = new Truck(truckMake, truckModel, truckYear);
            truck.setCargoCapacity(capacity);
            truck.setTransmissionType(transmission);

            // --- Display details ---
            System.out.println("\n--- Vehicle Information ---");
            car.displayDetails();
            moto.displayDetails();
            truck.displayDetails();

            // --- Explicit getters ---
            System.out.println("\n--- Using Getter Methods ---");
            System.out.println("Car: " + car.getMake() + " " + car.getModel() + " (" + car.getYear() +
                    "), " + car.getNumberOfDoors() + " doors, Fuel: " + car.getFuelType());

            System.out.println("Motorcycle: " + moto.getMake() + " " + moto.getModel() + " (" + moto.getYear() +
                    "), " + moto.getNumberOfWheels() + " wheels, Type: " + moto.getMotorcycleType());

            System.out.println("Truck: " + truck.getMake() + " " + truck.getModel() + " (" + truck.getYear() +
                    "), Cargo Capacity: " + truck.getCargoCapacity() + " tons, Transmission: " + truck.getTransmissionType());
        }
    }
}
