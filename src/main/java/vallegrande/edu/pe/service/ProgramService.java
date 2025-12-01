package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.Program;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProgramService {

    public void createProgram(Program program) throws SQLException {
        String sql = "INSERT INTO programs (name, description, age_range, academic_year, registration_fee, monthly_fee, capacity, is_active) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, program.getName());
            stmt.setString(2, program.getDescription());
            stmt.setString(3, program.getAgeRange());
            stmt.setInt(4, program.getAcademicYear());
            stmt.setBigDecimal(5, program.getRegistrationFee());
            stmt.setBigDecimal(6, program.getMonthlyFee());
            stmt.setInt(7, program.getCapacity());
            stmt.setBoolean(8, program.isActive());
            stmt.executeUpdate();
        }
    }

    public Program getProgramById(int id) throws SQLException {
        String sql = "SELECT * FROM programs WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Program p = new Program();
                    p.setId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setDescription(rs.getString("description"));
                    p.setAgeRange(rs.getString("age_range"));
                    p.setAcademicYear(rs.getInt("academic_year"));
                    p.setRegistrationFee(rs.getBigDecimal("registration_fee"));
                    p.setMonthlyFee(rs.getBigDecimal("monthly_fee"));
                    p.setCapacity(rs.getInt("capacity"));
                    p.setActive(rs.getBoolean("is_active"));
                    p.setCreatedAt(rs.getTimestamp("created_at"));
                    return p;
                }
            }
        }
        return null;
    }

    public List<Program> getAllPrograms() throws SQLException {
        List<Program> list = new ArrayList<>();
        String sql = "SELECT * FROM programs ORDER BY name";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Program p = new Program();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setDescription(rs.getString("description"));
                p.setAgeRange(rs.getString("age_range"));
                p.setAcademicYear(rs.getInt("academic_year"));
                p.setRegistrationFee(rs.getBigDecimal("registration_fee"));
                p.setMonthlyFee(rs.getBigDecimal("monthly_fee"));
                p.setCapacity(rs.getInt("capacity"));
                p.setActive(rs.getBoolean("is_active"));
                p.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(p);
            }
        }
        return list;
    }

    public void updateProgram(Program program) throws SQLException {
        String sql = "UPDATE programs SET name=?, description=?, age_range=?, academic_year=?, registration_fee=?, monthly_fee=?, capacity=?, is_active=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, program.getName());
            stmt.setString(2, program.getDescription());
            stmt.setString(3, program.getAgeRange());
            stmt.setInt(4, program.getAcademicYear());
            stmt.setBigDecimal(5, program.getRegistrationFee());
            stmt.setBigDecimal(6, program.getMonthlyFee());
            stmt.setInt(7, program.getCapacity());
            stmt.setBoolean(8, program.isActive());
            stmt.setInt(9, program.getId());
            stmt.executeUpdate();
        }
    }

    public void deleteProgram(int id) throws SQLException {
        String sql = "DELETE FROM programs WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
