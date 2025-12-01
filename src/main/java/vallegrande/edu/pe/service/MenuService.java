package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.Menu;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuService {

    public List<Menu> getAll() throws SQLException {
        List<Menu> list = new ArrayList<>();
        String sql = "SELECT * FROM menus ORDER BY date, type";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Menu m = new Menu();
                m.setId(rs.getInt("id"));
                m.setDate(rs.getDate("date"));
                m.setType(rs.getString("type"));
                m.setMealDescription(rs.getString("meal_description"));
                list.add(m);
            }
        }
        return list;
    }

    public void create(Menu menu) throws SQLException {
        String sql = "INSERT INTO menus (date, type, meal_description) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, menu.getDate());
            stmt.setString(2, menu.getType());
            stmt.setString(3, menu.getMealDescription());
            
            stmt.executeUpdate();
        }
    }

    public void update(Menu menu) throws SQLException {
        String sql = "UPDATE menus SET date=?, type=?, meal_description=? WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, menu.getDate());
            stmt.setString(2, menu.getType());
            stmt.setString(3, menu.getMealDescription());
            stmt.setInt(4, menu.getId());
            
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM menus WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
