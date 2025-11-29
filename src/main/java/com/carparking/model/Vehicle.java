package com.carparking.model;
import com.carparking.enums.SpotType;
import com.carparking.enums.VehicleType;
import java.util.Objects;

public abstract sealed class Vehicle permits Car, Motorcycle, Truck, Van {
    private final Long id;
    private final String licensePlate;
    private final VehicleType vehicleType;
    private final String ownerName;
    private final String ownerPhone;
    private final String color;

    protected Vehicle(Long id, String licensePlate, VehicleType vehicleType,
                     String ownerName, String ownerPhone, String color) {
        this.id = id;
        this.licensePlate = Objects.requireNonNull(licensePlate, "License plate cannot be null");
        this.vehicleType = Objects.requireNonNull(vehicleType, "Vehicle type cannot be null");
        this.ownerName = Objects.requireNonNull(ownerName, "Owner name cannot be null");
        this.ownerPhone = ownerPhone;
        this.color = color;
    }

    protected Vehicle(String licensePlate, VehicleType vehicleType,
                     String ownerName, String ownerPhone, String color) {
        this(null, licensePlate, vehicleType, ownerName, ownerPhone, color);
    }

    public Long getId() {
        return id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getOwnerPhone() {
        return ownerPhone;
    }

    public String getColor() {
        return color;
    }

    public abstract String getDescription();

    public abstract boolean canParkIn(SpotType spotType);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(licensePlate, vehicle.licensePlate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(licensePlate);
    }

    @Override
    public String toString() {
        return getDescription() + " [" + licensePlate + "] owned by " + ownerName;
    }
}
