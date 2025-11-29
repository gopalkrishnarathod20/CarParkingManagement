package com.carparking.model;

import com.carparking.enums.VehicleType;
import com.carparking.enums.SpotType;
public final class Van extends Vehicle {
    private final int seatingCapacity;

    public Van(Long id, String licensePlate, String ownerName, String ownerPhone,
              String color, int seatingCapacity) {
        super(id, licensePlate, VehicleType.VAN, ownerName, ownerPhone, color);
        this.seatingCapacity = seatingCapacity;
    }

    public Van(String licensePlate, String ownerName, String ownerPhone,
              String color, int seatingCapacity) {
        this(null, licensePlate, ownerName, ownerPhone, color, seatingCapacity);
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    @Override
    public String getDescription() {
        return getColor() != null
            ? getColor() + " Van (" + seatingCapacity + " seats)"
            : "Van (" + seatingCapacity + " seats)";
    }

    @Override
    public boolean canParkIn(SpotType spotType) {
        return spotType == SpotType.LARGE || spotType == SpotType.STANDARD;
    }
}
