package com.pluralsight;

// Truck.java
public class Truck implements Vehicle, TruckVehicle {
    private final String make;
    private final String model;
    private final int year;
    private double cargoCapacity;
    private String transmissionType;

    public Truck(String make, String model, int year) {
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
    public void setCargoCapacity(double tons) { this.cargoCapacity = tons; }

    @Override
    public double getCargoCapacity() { return cargoCapacity; }

    @Override
    public void setTransmissionType(String transmission) { this.transmissionType = transmission; }

    @Override
    public String getTransmissionType() { return transmissionType; }

    public void displayDetails() {
        System.out.println("Truck: " + year + " " + make + " " + model +
                ", Capacity: " + cargoCapacity + " tons, Transmission: " + transmissionType);
    }
}

