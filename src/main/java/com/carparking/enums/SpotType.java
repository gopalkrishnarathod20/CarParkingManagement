package com.carparking.enums;

public enum SpotType {
    COMPACT("Compact", 1.0),
    STANDARD("Standard", 1.5),
    LARGE("Large", 2.0),
    HANDICAPPED("Handicapped", 1.5);

    private final String displayName;
    private final double rateFactor;

    SpotType(String displayName, double rateFactor) {
        this.displayName = displayName;
        this.rateFactor = rateFactor;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getRateFactor() {
        return rateFactor;
    }

    @Override
    public String toString() {
        return displayName + " (rate factor: " + rateFactor + ")";
    }
}
