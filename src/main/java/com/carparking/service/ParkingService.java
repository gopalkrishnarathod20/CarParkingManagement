 package com.carparking.service;

import com.carparking.enums.SessionStatus;
import com.carparking.enums.SpotType;
import com.carparking.model.*;
import com.carparking.repository.*;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ParkingService {
    private final VehicleRepository vehicleRepo;
    private final ParkingSpotRepository spotRepo;
    private final ParkingSessionRepository sessionRepo;
    private final ParkingFee parkingFee;

    public ParkingService() {
        this.vehicleRepo = new VehicleRepository();
        this.spotRepo = new ParkingSpotRepository();
        this.sessionRepo = new ParkingSessionRepository();
        this.parkingFee = ParkingFee.standard();
    }

    public ParkingService(VehicleRepository vehicleRepo,
                         ParkingSpotRepository spotRepo,
                         ParkingSessionRepository sessionRepo,
                         ParkingFee parkingFee) {
        this.vehicleRepo = vehicleRepo;
        this.spotRepo = spotRepo;
        this.sessionRepo = sessionRepo;
        this.parkingFee = parkingFee;
    }

    public Long registerVehicle(Vehicle vehicle) throws SQLException {
        var existing = vehicleRepo.findByLicensePlate(vehicle.getLicensePlate());
        if (existing.isPresent()) {
            System.out.println("Vehicle already registered: " + vehicle.getLicensePlate());
            return existing.get().getId();
        }
        return vehicleRepo.save(vehicle);
    }

    public Long createParkingSpot(String spotNumber, SpotType type, int floor) throws SQLException {
        var spot = new ParkingSpot(spotNumber, type, floor);
        var id = spotRepo.save(spot);
        spot.setId(id);
        return id;
    }

    public void createMultipleParkingSpots(SpotType type, int count, int floor, String... prefixes) throws SQLException {
        var prefix = prefixes.length > 0 ? prefixes[0] : "P";
        for (int i = 1; i <= count; i++) {
            var spotNumber = prefix + "-" + type.name().charAt(0) + "-" + String.format("%03d", i);
            createParkingSpot(spotNumber, type, floor);
        }
    }

    public Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle) throws SQLException {
        var availableSpots = spotRepo.findAvailableSpots();

        Predicate<ParkingSpot> isNotOccupied = spot -> !spot.isOccupied();
        Predicate<ParkingSpot> canAccommodateVehicle = spot -> vehicle.canParkIn(spot.getSpotType());

        return availableSpots.stream()
                .filter(isNotOccupied.and(canAccommodateVehicle))
                .findFirst();
    }

    public Long parkVehicle(String licensePlate) throws SQLException {
        var vehicleOpt = vehicleRepo.findByLicensePlate(licensePlate);
        if (vehicleOpt.isEmpty()) {
            throw new SQLException("Vehicle not found: " + licensePlate);
        }

        var vehicle = vehicleOpt.get();
        var activeSessions = sessionRepo.findActiveSessionsByVehicle(vehicle.getId());
        if (!activeSessions.isEmpty()) {
            throw new SQLException("Vehicle is already parked: " + licensePlate);
        }

        var spotOpt = findAvailableSpot(vehicle);
        if (spotOpt.isEmpty()) {
            throw new SQLException("No available parking spot for vehicle: " + licensePlate);
        }

        var spot = spotOpt.get();
        spot.setOccupied(true);
        spotRepo.save(spot);

        var session = new ParkingSession(vehicle.getId(), spot.getId());
        return sessionRepo.save(session);
    }

    public BigDecimal exitVehicle(String licensePlate) throws SQLException {
        var vehicleOpt = vehicleRepo.findByLicensePlate(licensePlate);
        if (vehicleOpt.isEmpty()) {
            throw new SQLException("Vehicle not found: " + licensePlate);
        }

        var vehicle = vehicleOpt.get();
        var activeSessions = sessionRepo.findActiveSessionsByVehicle(vehicle.getId());
        if (activeSessions.isEmpty()) {
            throw new SQLException("No active parking session for vehicle: " + licensePlate);
        }

        var session = activeSessions.get(0);
        var fee = parkingFee.calculateFee(session.getDurationInMinutes());

        var updatedSession = session
                .withExitTime(LocalDateTime.now())
                .withParkingFee(fee)
                .withStatus(SessionStatus.COMPLETED);
        sessionRepo.save(updatedSession);

        var spotOpt = spotRepo.findById(session.spotId());
        if (spotOpt.isPresent()) {
            var spot = spotOpt.get();
            spot.setOccupied(false);
            spotRepo.save(spot);
        }

        return fee;
    }

    public List<ParkingSpot> getAvailableSpots() throws SQLException {
        return spotRepo.findAvailableSpots();
    }

    public List<ParkingSpot> getAvailableSpotsByType(SpotType type) throws SQLException {
        Predicate<ParkingSpot> isAvailable = spot -> !spot.isOccupied();

        return spotRepo.findByType(type).stream()
                .filter(isAvailable)
                .collect(Collectors.toList());
    }

    public List<Vehicle> getAllVehicles() throws SQLException {
        return vehicleRepo.findAll();
    }

    public List<ParkingSession> getActiveSessions() throws SQLException {
        return sessionRepo.findActiveSessions();
    }

    public List<ParkingSession> getAllSessions() throws SQLException {
        return sessionRepo.findAll();
    }

    public Optional<Vehicle> findVehicleByLicensePlate(String licensePlate) throws SQLException {
        return vehicleRepo.findByLicensePlate(licensePlate);
    }

    public List<ParkingSpot> getAllParkingSpots() throws SQLException {
        return spotRepo.findAll();
    }

// returns the highest numeric suffix (e.g. 23 for P-C-023) for a given prefix/type/floor
public int findMaxSequenceForPrefixType(String prefix, SpotType type, int floor) throws SQLException {
    // pattern e.g. "P-C-%"  (assumes format PREFIX-<TYPECHAR>-NNN)
    String likePattern = prefix + "-" + type.name().charAt(0) + "-%";
    String sql = "SELECT spot_number FROM parking_spots WHERE spot_number LIKE ? AND floor_number = ? ORDER BY spot_number DESC LIMIT 1";

    try (var conn = DatabaseConnection.getConnection();
         var stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, likePattern);
        stmt.setInt(2, floor);
        try (var rs = stmt.executeQuery()) {
            if (rs.next()) {
                String spotNumber = rs.getString("spot_number");
                // extract last numeric group
                var m = java.util.regex.Pattern.compile("(\\d+)$").matcher(spotNumber);
                if (m.find()) {
                    return Integer.parseInt(m.group(1));
                }
            }
        }
    }
    return 0;
}
}


