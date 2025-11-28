package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.Program;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProgramService {

    public List<Program> getAll() throws SQLException {
        List<Program> list = new ArrayList<>();
        String sql = "SELECT * FROM programs WHERE is_active = TRUE ORDER BY name";
        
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
}
