package com.pluralsight;

// CarVehicle.java
// Interface for car-specific attributes
public interface CarVehicle {
    void setNumberOfDoors(int doors);
    int getNumberOfDoors();

    void setFuelType(String fuelType); // petrol, diesel, electric
    String getFuelType();
}
