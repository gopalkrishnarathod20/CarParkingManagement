package com.carparking.model;

import com.carparking.enums.VehicleType;
import com.carparking.enums.SpotType;
public final class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    public Motorcycle(Long id, String licensePlate, String ownerName, String ownerPhone,
                     String color, boolean hasSidecar) {
        super(id, licensePlate, VehicleType.MOTORCYCLE, ownerName, ownerPhone, color);
        this.hasSidecar = hasSidecar;
    }

    public Motorcycle(String licensePlate, String ownerName, String ownerPhone,
                     String color, boolean hasSidecar) {
        this(null, licensePlate, ownerName, ownerPhone, color, hasSidecar);
    }

    public Motorcycle(String licensePlate, String ownerName, String ownerPhone, String color) {
        this(licensePlate, ownerName, ownerPhone, color, false);
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

    @Override
    public String getDescription() {
        String desc = getColor() != null ? getColor() + " Motorcycle" : "Motorcycle";
        return hasSidecar ? desc + " with sidecar" : desc;
    }

    @Override
    public boolean canParkIn(SpotType spotType) {
        return true;
    }
}
