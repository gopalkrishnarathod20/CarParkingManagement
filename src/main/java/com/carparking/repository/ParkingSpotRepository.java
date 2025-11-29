package com.carparking.repository;

import com.carparking.enums.SpotType;
import com.carparking.model.ParkingSpot;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ParkingSpotRepository {

    public Long save(ParkingSpot spot) throws SQLException {
        if (spot.getId() == null) {
            return insert(spot);
        } else {
            update(spot);
            return spot.getId();
        }
    }

    private Long insert(ParkingSpot spot) throws SQLException {
        var sql = """
            INSERT INTO parking_spots (spot_number, spot_type, is_occupied, floor_number, created_at, updated_at)
            VALUES (?, ?, ?, ?, ?, ?)
            RETURNING id
            """;

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, spot.getSpotNumber());
            stmt.setString(2, spot.getSpotType().name());
            stmt.setBoolean(3, spot.isOccupied());
            stmt.setInt(4, spot.getFloorNumber());
            stmt.setTimestamp(5, Timestamp.valueOf(spot.getCreatedAt()));
            stmt.setTimestamp(6, Timestamp.valueOf(spot.getUpdatedAt()));

            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("id");
                }
            }
        }
        throw new SQLException("Failed to insert parking spot");
    }

    private void update(ParkingSpot spot) throws SQLException {
        var sql = """
            UPDATE parking_spots
            SET spot_type = ?, is_occupied = ?, floor_number = ?, updated_at = ?
            WHERE id = ?
            """;

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, spot.getSpotType().name());
            stmt.setBoolean(2, spot.isOccupied());
            stmt.setInt(3, spot.getFloorNumber());
            stmt.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(5, spot.getId());

            stmt.executeUpdate();
        }
    }

    public Optional<ParkingSpot> findById(Long id) throws SQLException {
        var sql = "SELECT * FROM parking_spots WHERE id = ?";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToSpot(rs));
                }
            }
        }
        return Optional.empty();
    }

    public Optional<ParkingSpot> findBySpotNumber(String spotNumber) throws SQLException {
        var sql = "SELECT * FROM parking_spots WHERE spot_number = ?";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, spotNumber);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToSpot(rs));
                }
            }
        }
        return Optional.empty();
    }

    public List<ParkingSpot> findAll() throws SQLException {
        var spots = new ArrayList<ParkingSpot>();
        var sql = "SELECT * FROM parking_spots ORDER BY spot_number";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.createStatement();
             var rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                spots.add(mapResultSetToSpot(rs));
            }
        }
        return spots;
    }

    public List<ParkingSpot> findAvailableSpots() throws SQLException {
        var spots = new ArrayList<ParkingSpot>();
        var sql = "SELECT * FROM parking_spots WHERE is_occupied = false ORDER BY floor_number, spot_number";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.createStatement();
             var rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                spots.add(mapResultSetToSpot(rs));
            }
        }
        return spots;
    }

    public List<ParkingSpot> findByType(SpotType type) throws SQLException {
        var spots = new ArrayList<ParkingSpot>();
        var sql = "SELECT * FROM parking_spots WHERE spot_type = ? ORDER BY spot_number";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, type.name());
            try (var rs = stmt.executeQuery()) {
                while (rs.next()) {
                    spots.add(mapResultSetToSpot(rs));
                }
            }
        }
        return spots;
    }

    public void delete(Long id) throws SQLException {
        var sql = "DELETE FROM parking_spots WHERE id = ?";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    private ParkingSpot mapResultSetToSpot(ResultSet rs) throws SQLException {
        return new ParkingSpot(
            rs.getLong("id"),
            rs.getString("spot_number"),
            SpotType.valueOf(rs.getString("spot_type")),
            rs.getBoolean("is_occupied"),
            rs.getInt("floor_number"),
            rs.getTimestamp("created_at").toLocalDateTime(),
            rs.getTimestamp("updated_at").toLocalDateTime()
        );
    }
}
