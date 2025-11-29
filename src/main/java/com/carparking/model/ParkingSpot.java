package com.carparking.model;

import com.carparking.enums.SpotType;
import java.time.LocalDateTime;
import java.util.Objects;

public class ParkingSpot {
    private Long id;
    private String spotNumber;
    private SpotType spotType;
    private boolean isOccupied;
    private int floorNumber;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ParkingSpot() {
        this.isOccupied = false;
    }

    public ParkingSpot(String spotNumber, SpotType spotType, int floorNumber) {
        this();
        this.spotNumber = Objects.requireNonNull(spotNumber, "Spot number cannot be null");
        this.spotType = Objects.requireNonNull(spotType, "Spot type cannot be null");
        this.floorNumber = floorNumber;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public ParkingSpot(Long id, String spotNumber, SpotType spotType,
                      boolean isOccupied, int floorNumber,
                      LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.spotNumber = spotNumber;
        this.spotType = spotType;
        this.isOccupied = isOccupied;
        this.floorNumber = floorNumber;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(String spotNumber) {
        this.spotNumber = spotNumber;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public void setSpotType(SpotType spotType) {
        this.spotType = spotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
        this.updatedAt = LocalDateTime.now();
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ParkingSpot that = (ParkingSpot) o;
        return Objects.equals(spotNumber, that.spotNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(spotNumber);
    }

    @Override
    public String toString() {
        return "ParkingSpot{" +
                "spotNumber='" + spotNumber + '\'' +
                ", spotType=" + spotType +
                ", isOccupied=" + isOccupied +
                ", floorNumber=" + floorNumber +
                '}';
    }
}
