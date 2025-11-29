package com.carparking.model;

import com.carparking.enums.VehicleType;
import com.carparking.enums.SpotType;
public final class Truck extends Vehicle {
    private final double loadCapacity;

    public Truck(Long id, String licensePlate, String ownerName, String ownerPhone,
                String color, double loadCapacity) {
        super(id, licensePlate, VehicleType.TRUCK, ownerName, ownerPhone, color);
        this.loadCapacity = loadCapacity;
    }

    public Truck(String licensePlate, String ownerName, String ownerPhone,
                String color, double loadCapacity) {
        this(null, licensePlate, ownerName, ownerPhone, color, loadCapacity);
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    @Override
    public String getDescription() {
        return getColor() != null
            ? getColor() + " Truck (" + loadCapacity + " tons)"
            : "Truck (" + loadCapacity + " tons)";
    }

    @Override
    public boolean canParkIn(SpotType spotType) {
        return spotType == SpotType.LARGE;
    }
}
