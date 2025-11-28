package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {

    public List<User> getAll() throws SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                u.setAdmin(rs.getBoolean("is_admin"));
                u.setPhone(rs.getString("phone"));
                u.setActive(rs.getBoolean("is_active"));
                list.add(u);
            }
        }
        return list;
    }

    public void create(User user) throws SQLException {
        String sql = "INSERT INTO users (name, email, password, role, is_admin, phone, is_active) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPassword()); // Plain text for now
            stmt.setString(4, user.getRole());
            stmt.setBoolean(5, user.isAdmin());
            stmt.setString(6, user.getPhone());
            stmt.setBoolean(7, user.isActive());
            
            stmt.executeUpdate();
        }
    }

    public void update(User user) throws SQLException {
        String sql = "UPDATE users SET name=?, email=?, role=?, is_admin=?, phone=?, is_active=? WHERE id=?";
        // Note: Password update usually handled separately or if not empty
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getRole());
            stmt.setBoolean(4, user.isAdmin());
            stmt.setString(5, user.getPhone());
            stmt.setBoolean(6, user.isActive());
            stmt.setInt(7, user.getId());
            
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
