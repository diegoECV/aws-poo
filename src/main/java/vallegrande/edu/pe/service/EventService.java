package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.Event;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventService {

    public List<Event> getAll() throws SQLException {
        List<Event> list = new ArrayList<>();
        String sql = "SELECT * FROM events ORDER BY start_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Event e = new Event();
                e.setId(rs.getInt("id"));
                e.setTitle(rs.getString("title"));
                e.setDescription(rs.getString("description"));
                e.setStartDate(rs.getTimestamp("start_date"));
                e.setEndDate(rs.getTimestamp("end_date"));
                e.setType(rs.getString("type"));
                e.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(e);
            }
        }
        return list;
    }

    public void create(Event event) throws SQLException {
        String sql = "INSERT INTO events (title, description, start_date, end_date, type) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, event.getTitle());
            stmt.setString(2, event.getDescription());
            stmt.setTimestamp(3, new Timestamp(event.getStartDate().getTime()));
            stmt.setTimestamp(4, event.getEndDate() != null ? new Timestamp(event.getEndDate().getTime()) : null);
            stmt.setString(5, event.getType());
            
            stmt.executeUpdate();
        }
    }

    public void update(Event event) throws SQLException {
        String sql = "UPDATE events SET title=?, description=?, start_date=?, end_date=?, type=? WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, event.getTitle());
            stmt.setString(2, event.getDescription());
            stmt.setTimestamp(3, new Timestamp(event.getStartDate().getTime()));
            stmt.setTimestamp(4, event.getEndDate() != null ? new Timestamp(event.getEndDate().getTime()) : null);
            stmt.setString(5, event.getType());
            stmt.setInt(6, event.getId());
            
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM events WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
