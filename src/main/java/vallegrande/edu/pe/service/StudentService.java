package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    public List<Student> getAll() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY last_name, first_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setParentId(rs.getInt("parent_id"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setDob(rs.getDate("dob"));
                s.setGender(rs.getString("gender"));
                s.setAllergies(rs.getString("allergies"));
                s.setMedicalInfo(rs.getString("medical_info"));
                s.setCreatedAt(rs.getTimestamp("created_at"));
                s.setUpdatedAt(rs.getTimestamp("updated_at"));
                list.add(s);
            }
        }
        return list;
    }
}
