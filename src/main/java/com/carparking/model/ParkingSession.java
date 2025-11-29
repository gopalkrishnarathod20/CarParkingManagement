package com.carparking.model;

import com.carparking.enums.SessionStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public record ParkingSession(
    Long id,
    Long vehicleId,
    Long spotId,
    LocalDateTime entryTime,
    LocalDateTime exitTime,
    BigDecimal parkingFee,
    SessionStatus sessionStatus,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public ParkingSession {
        Objects.requireNonNull(vehicleId, "Vehicle ID cannot be null");
        Objects.requireNonNull(spotId, "Spot ID cannot be null");
        Objects.requireNonNull(entryTime, "Entry time cannot be null");
        Objects.requireNonNull(sessionStatus, "Session status cannot be null");
        if (parkingFee == null) {
            parkingFee = BigDecimal.ZERO;
        }
    }

    public ParkingSession(Long vehicleId, Long spotId) {
        this(null, vehicleId, spotId, LocalDateTime.now(), null,
             BigDecimal.ZERO, SessionStatus.ACTIVE,
             LocalDateTime.now(), LocalDateTime.now());
    }

    public ParkingSession withExitTime(LocalDateTime exitTime) {
        return new ParkingSession(id, vehicleId, spotId, entryTime, exitTime,
                                 parkingFee, sessionStatus, createdAt, LocalDateTime.now());
    }

    public ParkingSession withParkingFee(BigDecimal parkingFee) {
        return new ParkingSession(id, vehicleId, spotId, entryTime, exitTime,
                                 parkingFee, sessionStatus, createdAt, LocalDateTime.now());
    }

    public ParkingSession withStatus(SessionStatus status) {
        return new ParkingSession(id, vehicleId, spotId, entryTime, exitTime,
                                 parkingFee, status, createdAt, LocalDateTime.now());
    }

    public boolean isActive() {
        return sessionStatus == SessionStatus.ACTIVE && exitTime == null;
    }

    public long getDurationInMinutes() {
        var endTime = exitTime != null ? exitTime : LocalDateTime.now();
        return java.time.Duration.between(entryTime, endTime).toMinutes();
    }
}
