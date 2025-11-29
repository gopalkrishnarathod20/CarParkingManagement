package com.carparking.repository;

import com.carparking.enums.SessionStatus;
import com.carparking.model.ParkingSession;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ParkingSessionRepository {

    public Long save(ParkingSession session) throws SQLException {
        if (session.id() == null) {
            return insert(session);
        } else {
            update(session);
            return session.id();
        }
    }

    private Long insert(ParkingSession session) throws SQLException {
        var sql = """
            INSERT INTO parking_sessions
            (vehicle_id, spot_id, entry_time, exit_time, parking_fee, session_status, created_at, updated_at)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            RETURNING id
            """;

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, session.vehicleId());
            stmt.setLong(2, session.spotId());
            stmt.setTimestamp(3, Timestamp.valueOf(session.entryTime()));
            stmt.setTimestamp(4, session.exitTime() != null ? Timestamp.valueOf(session.exitTime()) : null);
            stmt.setBigDecimal(5, session.parkingFee());
            stmt.setString(6, session.sessionStatus().name());
            stmt.setTimestamp(7, Timestamp.valueOf(session.createdAt()));
            stmt.setTimestamp(8, Timestamp.valueOf(session.updatedAt()));

            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("id");
                }
            }
        }
        throw new SQLException("Failed to insert parking session");
    }

    private void update(ParkingSession session) throws SQLException {
        var sql = """
            UPDATE parking_sessions
            SET exit_time = ?, parking_fee = ?, session_status = ?, updated_at = ?
            WHERE id = ?
            """;

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setTimestamp(1, session.exitTime() != null ? Timestamp.valueOf(session.exitTime()) : null);
            stmt.setBigDecimal(2, session.parkingFee());
            stmt.setString(3, session.sessionStatus().name());
            stmt.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(5, session.id());

            stmt.executeUpdate();
        }
    }

    public Optional<ParkingSession> findById(Long id) throws SQLException {
        var sql = "SELECT * FROM parking_sessions WHERE id = ?";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToSession(rs));
                }
            }
        }
        return Optional.empty();
    }

    public List<ParkingSession> findActiveSessionsByVehicle(Long vehicleId) throws SQLException {
        var sessions = new ArrayList<ParkingSession>();
        var sql = """
            SELECT * FROM parking_sessions
            WHERE vehicle_id = ? AND session_status = 'ACTIVE'
            ORDER BY entry_time DESC
            """;

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, vehicleId);
            try (var rs = stmt.executeQuery()) {
                while (rs.next()) {
                    sessions.add(mapResultSetToSession(rs));
                }
            }
        }
        return sessions;
    }

    public List<ParkingSession> findActiveSessionsBySpot(Long spotId) throws SQLException {
        var sessions = new ArrayList<ParkingSession>();
        var sql = """
            SELECT * FROM parking_sessions
            WHERE spot_id = ? AND session_status = 'ACTIVE'
            ORDER BY entry_time DESC
            """;

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, spotId);
            try (var rs = stmt.executeQuery()) {
                while (rs.next()) {
                    sessions.add(mapResultSetToSession(rs));
                }
            }
        }
        return sessions;
    }

    public List<ParkingSession> findAll() throws SQLException {
        var sessions = new ArrayList<ParkingSession>();
        var sql = "SELECT * FROM parking_sessions ORDER BY entry_time DESC";

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.createStatement();
             var rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                sessions.add(mapResultSetToSession(rs));
            }
        }
        return sessions;
    }

    public List<ParkingSession> findActiveSessions() throws SQLException {
        var sessions = new ArrayList<ParkingSession>();
        var sql = """
            SELECT * FROM parking_sessions
            WHERE session_status = 'ACTIVE'
            ORDER BY entry_time DESC
            """;

        try (var conn = DatabaseConnection.getConnection();
             var stmt = conn.createStatement();
             var rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                sessions.add(mapResultSetToSession(rs));
            }
        }
        return sessions;
    }

    private ParkingSession mapResultSetToSession(ResultSet rs) throws SQLException {
        var exitTimestamp = rs.getTimestamp("exit_time");
        return new ParkingSession(
            rs.getLong("id"),
            rs.getLong("vehicle_id"),
            rs.getLong("spot_id"),
            rs.getTimestamp("entry_time").toLocalDateTime(),
            exitTimestamp != null ? exitTimestamp.toLocalDateTime() : null,
            rs.getBigDecimal("parking_fee"),
            SessionStatus.valueOf(rs.getString("session_status")),
            rs.getTimestamp("created_at").toLocalDateTime(),
            rs.getTimestamp("updated_at").toLocalDateTime()
        );
    }
}
