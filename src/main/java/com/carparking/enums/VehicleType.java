package com.carparking.enums;

public enum VehicleType {
    CAR("Car", 1),
    MOTORCYCLE("Motorcycle", 0.5),
    TRUCK("Truck", 2),
    VAN("Van", 1.5);

    private final String displayName;
    private final double sizeFactor;

    VehicleType(String displayName, double sizeFactor) {
        this.displayName = displayName;
        this.sizeFactor = sizeFactor;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getSizeFactor() {
        return sizeFactor;
    }

    public boolean canFitIn(SpotType spotType) {
        return switch (this) {
            case MOTORCYCLE -> true;
            case CAR -> spotType != SpotType.COMPACT || spotType == SpotType.COMPACT;
            case VAN -> spotType == SpotType.LARGE || spotType == SpotType.STANDARD;
            case TRUCK -> spotType == SpotType.LARGE;
        };
    }

    @Override
    public String toString() {
        return displayName + " (size factor: " + sizeFactor + ")";
    }
}
