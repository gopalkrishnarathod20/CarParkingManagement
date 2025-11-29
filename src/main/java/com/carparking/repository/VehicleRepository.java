package com.carparking.repository;

import com.carparking.enums.VehicleType;
import com.carparking.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VehicleRepository {

    public Long save(Vehicle vehicle) throws SQLException {
        var sql = """
            INSERT INTO vehicles (license_plate, vehicle_type, owner_name, owner_phone, color)
            VALUES (?, ?, ?, ?, ?)
            ON CONFLICT (license_plate) DO UPDATE
            SET owner_name = EXCLUDED.owner_name,
                owner_phone = EXCLUDED.owner_phone,
                color = EXCLUDED.color
            RETURNING id
            """;

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, vehicle.getLicensePlate());
            stmt.setString(2, vehicle.getVehicleType().name());
            stmt.setString(3, vehicle.getOwnerName());
            stmt.setString(4, vehicle.getOwnerPhone());
            stmt.setString(5, vehicle.getColor());

            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("id");
                }
            }
        }
        throw new SQLException("Failed to save vehicle");
    }

    public Optional<Vehicle> findById(Long id) throws SQLException {
        var sql = "SELECT * FROM vehicles WHERE id = ?";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToVehicle(rs));
                }
            }
        }
        return Optional.empty();
    }

    public Optional<Vehicle> findByLicensePlate(String licensePlate) throws SQLException {
        var sql = "SELECT * FROM vehicles WHERE license_plate = ?";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, licensePlate);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToVehicle(rs));
                }
            }
        }
        return Optional.empty();
    }

    public List<Vehicle> findAll() throws SQLException {
        var vehicles = new ArrayList<Vehicle>();
        var sql = "SELECT * FROM vehicles ORDER BY created_at DESC";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.createStatement();
             var rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                vehicles.add(mapResultSetToVehicle(rs));
            }
        }
        return vehicles;
    }

    public void delete(Long id) throws SQLException {
        var sql = "DELETE FROM vehicles WHERE id = ?";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    private Vehicle mapResultSetToVehicle(ResultSet rs) throws SQLException {
        var id = rs.getLong("id");
        var licensePlate = rs.getString("license_plate");
        var vehicleType = VehicleType.valueOf(rs.getString("vehicle_type"));
        var ownerName = rs.getString("owner_name");
        var ownerPhone = rs.getString("owner_phone");
        var color = rs.getString("color");

        return switch (vehicleType) {
            case CAR -> new Car(id, licensePlate, ownerName, ownerPhone, color, 4);
            case MOTORCYCLE -> new Motorcycle(id, licensePlate, ownerName, ownerPhone, color, false);
            case TRUCK -> new Truck(id, licensePlate, ownerName, ownerPhone, color, 2.0);
            case VAN -> new Van(id, licensePlate, ownerName, ownerPhone, color, 8);
        };
    }
}
