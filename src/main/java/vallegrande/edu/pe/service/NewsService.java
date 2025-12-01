package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.News;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NewsService {

    public List<News> getAll() throws SQLException {
        List<News> list = new ArrayList<>();
        String sql = "SELECT * FROM news ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                News n = new News();
                n.setId(rs.getInt("id"));
                n.setTitle(rs.getString("title"));
                n.setContent(rs.getString("content"));
                n.setImageUrl(rs.getString("image_url"));
                n.setImageData(rs.getBytes("image_data"));
                n.setImageType(rs.getString("image_type"));
                n.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(n);
            }
        }
        return list;
    }

    public void create(News news) throws SQLException {
        String sql = "INSERT INTO news (title, content, image_url, image_data, image_type) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, news.getTitle());
            stmt.setString(2, news.getContent());
            stmt.setString(3, news.getImageUrl());
            stmt.setBytes(4, news.getImageData());
            stmt.setString(5, news.getImageType());
            
            stmt.executeUpdate();
        }
    }

    public void update(News news) throws SQLException {
        String sql = "UPDATE news SET title=?, content=?, image_url=?, image_data=?, image_type=? WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, news.getTitle());
            stmt.setString(2, news.getContent());
            stmt.setString(3, news.getImageUrl());
            stmt.setBytes(4, news.getImageData());
            stmt.setString(5, news.getImageType());
            stmt.setInt(6, news.getId());
            
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM news WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
