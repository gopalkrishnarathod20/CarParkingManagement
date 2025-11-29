package com.carparking.model;

import com.carparking.enums.VehicleType;
import com.carparking.enums.SpotType;
public final class Car extends Vehicle {
    private final int numberOfDoors;

    public Car(Long id, String licensePlate, String ownerName, String ownerPhone,
               String color, int numberOfDoors) {
        super(id, licensePlate, VehicleType.CAR, ownerName, ownerPhone, color);
        this.numberOfDoors = numberOfDoors;
    }

    public Car(String licensePlate, String ownerName, String ownerPhone,
               String color, int numberOfDoors) {
        this(null, licensePlate, ownerName, ownerPhone, color, numberOfDoors);
    }

    public Car(String licensePlate, String ownerName, String ownerPhone, String color) {
        this(licensePlate, ownerName, ownerPhone, color, 4);
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    @Override
    public String getDescription() {
        return getColor() != null
            ? getColor() + " " + numberOfDoors + "-door Car"
            : numberOfDoors + "-door Car";
    }

    @Override
    public boolean canParkIn(SpotType spotType) {
        return spotType != SpotType.COMPACT || numberOfDoors <= 2;
    }
}
