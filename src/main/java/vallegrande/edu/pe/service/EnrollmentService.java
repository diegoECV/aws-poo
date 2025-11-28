package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.Enrollment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    public List<Enrollment> getAll() throws SQLException {
        List<Enrollment> list = new ArrayList<>();
        // Join with students and programs to get names
        String sql = "SELECT e.*, s.first_name, s.last_name, p.name as program_name " +
                     "FROM enrollments e " +
                     "JOIN students s ON e.student_id = s.id " +
                     "JOIN programs p ON e.program_id = p.id " +
                     "ORDER BY e.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Enrollment e = new Enrollment();
                e.setId(rs.getInt("id"));
                e.setStudentId(rs.getInt("student_id"));
                e.setProgramId(rs.getInt("program_id"));
                e.setEnrollmentYear(rs.getInt("enrollment_year"));
                e.setEnrollmentPeriod(rs.getString("enrollment_period"));
                e.setStatus(rs.getString("status"));
                e.setObservations(rs.getString("observations"));
                e.setCreatedAt(rs.getTimestamp("created_at"));
                e.setUpdatedAt(rs.getTimestamp("updated_at"));
                
                // Set helper fields
                e.setStudentName(rs.getString("first_name") + " " + rs.getString("last_name"));
                e.setProgramName(rs.getString("program_name"));
                
                list.add(e);
            }
        }
        return list;
    }

    // Note: For creating an enrollment, we usually need an existing student and program.
    // For this phase, we'll assume they exist or are selected from UI.
    public void create(Enrollment enrollment) throws SQLException {
        String sql = "INSERT INTO enrollments (student_id, program_id, enrollment_year, enrollment_period, status, observations) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, enrollment.getStudentId());
            stmt.setInt(2, enrollment.getProgramId());
            stmt.setInt(3, enrollment.getEnrollmentYear());
            stmt.setString(4, enrollment.getEnrollmentPeriod());
            stmt.setString(5, enrollment.getStatus() != null ? enrollment.getStatus() : "pending");
            stmt.setString(6, enrollment.getObservations());
            
            stmt.executeUpdate();
        }
    }

    public void update(Enrollment enrollment) throws SQLException {
        String sql = "UPDATE enrollments SET student_id=?, program_id=?, enrollment_year=?, enrollment_period=?, status=?, observations=? WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, enrollment.getStudentId());
            stmt.setInt(2, enrollment.getProgramId());
            stmt.setInt(3, enrollment.getEnrollmentYear());
            stmt.setString(4, enrollment.getEnrollmentPeriod());
            stmt.setString(5, enrollment.getStatus());
            stmt.setString(6, enrollment.getObservations());
            stmt.setInt(7, enrollment.getId());
            
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM enrollments WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
