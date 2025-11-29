package com.carparking.util;

import com.carparking.model.*;
import com.carparking.enums.SpotType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DisplayHelper {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void printHeader(String title) {
        var line = "=".repeat(80);
        System.out.println("\n" + line);
        System.out.println(centerText(title, 80));
        System.out.println(line);
    }

    public static void printSubHeader(String title) {
        System.out.println("\n" + title);
        System.out.println("-".repeat(title.length()));
    }

    public static void printVehicle(Vehicle vehicle) {
        System.out.printf("ID: %d | License: %s | Type: %s | Owner: %s%n",
                vehicle.getId(),
                vehicle.getLicensePlate(),
                vehicle.getVehicleType().getDisplayName(),
                vehicle.getOwnerName());
    }

    public static void printVehicles(List<Vehicle> vehicles) {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }

        System.out.printf("%-5s %-15s %-15s %-20s %-15s%n",
                "ID", "License Plate", "Type", "Owner", "Color");
        System.out.println("-".repeat(75));

        vehicles.forEach(v -> System.out.printf("%-5d %-15s %-15s %-20s %-15s%n",
                v.getId(),
                v.getLicensePlate(),
                v.getVehicleType().getDisplayName(),
                v.getOwnerName(),
                v.getColor() != null ? v.getColor() : "N/A"));
    }

    public static void printParkingSpots(List<ParkingSpot> spots) {
        if (spots.isEmpty()) {
            System.out.println("No parking spots found.");
            return;
        }

        System.out.printf("%-5s %-12s %-15s %-10s %-8s%n",
                "ID", "Spot Number", "Type", "Floor", "Status");
        System.out.println("-".repeat(55));

        spots.forEach(s -> System.out.printf("%-5d %-12s %-15s %-10d %-8s%n",
                s.getId(),
                s.getSpotNumber(),
                s.getSpotType().getDisplayName(),
                s.getFloorNumber(),
                s.isOccupied() ? "Occupied" : "Available"));
    }

    public static void printSessions(List<ParkingSession> sessions) {
        if (sessions.isEmpty()) {
            System.out.println("No sessions found.");
            return;
        }

        System.out.printf("%-5s %-12s %-10s %-20s %-20s %-10s %-10s%n",
                "ID", "Vehicle ID", "Spot ID", "Entry Time", "Exit Time", "Fee", "Status");
        System.out.println("-".repeat(100));

        sessions.forEach(s -> System.out.printf("%-5d %-12d %-10d %-20s %-20s $%-9.2f %-10s%n",
                s.id(),
                s.vehicleId(),
                s.spotId(),
                formatDateTime(s.entryTime()),
                s.exitTime() != null ? formatDateTime(s.exitTime()) : "Active",
                s.parkingFee(),
                s.sessionStatus().getDisplayName()));
    }

    public static void printSuccess(String message) {
        System.out.println("\n✓ " + message);
    }

    public static void printError(String message) {
        System.err.println("\n✗ ERROR: " + message);
    }

    public static void printInfo(String message) {
        System.out.println("\nℹ " + message);
    }

    public static void printFee(BigDecimal fee) {
        System.out.printf("\nParking Fee: $%.2f%n", fee);
    }

    private static String centerText(String text, int width) {
        var padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text;
    }

    private static String formatDateTime(LocalDateTime dateTime) {
        return dateTime.format(FORMATTER);
    }
}
