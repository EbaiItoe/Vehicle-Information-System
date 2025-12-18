package com.pluralsight;

// TruckVehicle.java
// Interface for truck-specific attributes
public interface TruckVehicle {
    void setCargoCapacity(double tons);
    double getCargoCapacity();

    void setTransmissionType(String transmission); // manual, automatic
    String getTransmissionType();
}

