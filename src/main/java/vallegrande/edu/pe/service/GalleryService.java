package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.GalleryImage;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GalleryService {

    public List<GalleryImage> getAll() throws SQLException {
        List<GalleryImage> list = new ArrayList<>();
        String sql = "SELECT * FROM gallery_image ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                GalleryImage g = new GalleryImage();
                g.setId(rs.getInt("id"));
                g.setTitle(rs.getString("title"));
                g.setCategory(rs.getString("category"));
                g.setImageUrl(rs.getString("image_url"));
                g.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(g);
            }
        }
        return list;
    }

    public void create(GalleryImage image) throws SQLException {
        String sql = "INSERT INTO gallery_image (title, category, image_url) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, image.getTitle());
            stmt.setString(2, image.getCategory());
            stmt.setString(3, image.getImageUrl());
            
            stmt.executeUpdate();
        }
    }

    public void update(GalleryImage image) throws SQLException {
        String sql = "UPDATE gallery_image SET title=?, category=?, image_url=? WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, image.getTitle());
            stmt.setString(2, image.getCategory());
            stmt.setString(3, image.getImageUrl());
            stmt.setInt(4, image.getId());
            
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM gallery_image WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
