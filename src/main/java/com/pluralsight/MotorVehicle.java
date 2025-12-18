package com.pluralsight;

// MotorVehicle.java
// Interface for motorcycle-specific attributes
public interface MotorVehicle {
    void setNumberOfWheels(int wheels);
    int getNumberOfWheels();

    void setMotorcycleType(String type); // sport, cruiser, off-road
    String getMotorcycleType();
}
