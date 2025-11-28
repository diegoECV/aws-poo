package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.StudentReport;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportService {

    public List<StudentReport> getAll() throws SQLException {
        List<StudentReport> list = new ArrayList<>();
        // Join with students to get name if possible, or just raw
        // For now, let's try to join if students table exists and is linked
        // Schema says student_id links to students table (or user_id to users)
        // Let's assume student_id is valid
        String sql = "SELECT r.*, s.first_name, s.last_name FROM student_reports r " +
                     "LEFT JOIN students s ON r.student_id = s.id " +
                     "ORDER BY r.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                StudentReport r = new StudentReport();
                r.setId(rs.getInt("id"));
                r.setStudentId(rs.getInt("student_id"));
                r.setUserId(rs.getInt("user_id"));
                r.setTitle(rs.getString("title"));
                r.setContent(rs.getString("content"));
                r.setFileUrl(rs.getString("file_url"));
                r.setCreatedAt(rs.getTimestamp("created_at"));
                
                String sName = rs.getString("first_name");
                if (sName != null) {
                    r.setStudentName(sName + " " + rs.getString("last_name"));
                } else {
                    r.setStudentName("ID: " + r.getStudentId());
                }
                
                list.add(r);
            }
        }
        return list;
    }

    public void create(StudentReport report) throws SQLException {
        String sql = "INSERT INTO student_reports (student_id, user_id, title, content, file_url) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, report.getStudentId());
            stmt.setInt(2, report.getUserId());
            stmt.setString(3, report.getTitle());
            stmt.setString(4, report.getContent());
            stmt.setString(5, report.getFileUrl());
            
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM student_reports WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
