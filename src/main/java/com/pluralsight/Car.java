package com.pluralsight;

// Car.java
public class Car implements Vehicle, CarVehicle {
    private final String make;
    private final String model;
    private final int year;
    private int numberOfDoors;
    private String fuelType;

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    @Override
    public String getMake() { return make; }

    @Override
    public String getModel() { return model; }

    @Override
    public int getYear() { return year; }

    @Override
    public void setNumberOfDoors(int doors) { this.numberOfDoors = doors; }

    @Override
    public int getNumberOfDoors() { return numberOfDoors; }

    @Override
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }

    @Override
    public String getFuelType() { return fuelType; }

    public void displayDetails() {
        System.out.println("Car: " + year + " " + make + " " + model +
                ", Doors: " + numberOfDoors + ", Fuel: " + fuelType);
    }
}

