package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.Admission;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdmissionService {

    public List<Admission> getAll() throws SQLException {
        List<Admission> list = new ArrayList<>();
        String sql = "SELECT * FROM admissions ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Admission a = new Admission();
                a.setId(rs.getInt("id"));
                a.setParentName(rs.getString("parent_name"));
                a.setParentLastname(rs.getString("parent_lastname"));
                a.setEmail(rs.getString("email"));
                a.setDocType(rs.getString("doc_type"));
                a.setDocNumber(rs.getString("doc_number"));
                a.setPhone(rs.getString("phone"));
                a.setParentDob(rs.getDate("parent_dob"));
                a.setProgram(rs.getString("program"));
                a.setMessage(rs.getString("message"));
                a.setChildName(rs.getString("child_name"));
                a.setChildLastname(rs.getString("child_lastname"));
                a.setChildDob(rs.getDate("child_dob"));
                a.setChildGender(rs.getString("child_gender"));
                a.setAllergies(rs.getString("allergies"));
                a.setMedicalObservations(rs.getString("medical_observations"));
                a.setCreatedAt(rs.getTimestamp("created_at"));
                a.setStatus(rs.getString("status"));
                a.setUserId(rs.getObject("user_id") != null ? rs.getInt("user_id") : null);
                list.add(a);
            }
        }
        return list;
    }

    public void create(Admission admission) throws SQLException {
        String sql = "INSERT INTO admissions (parent_name, parent_lastname, email, doc_type, doc_number, phone, parent_dob, program, message, child_name, child_lastname, child_dob, child_gender, allergies, medical_observations, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, admission.getParentName());
            stmt.setString(2, admission.getParentLastname());
            stmt.setString(3, admission.getEmail());
            stmt.setString(4, admission.getDocType());
            stmt.setString(5, admission.getDocNumber());
            stmt.setString(6, admission.getPhone());
            stmt.setDate(7, admission.getParentDob());
            stmt.setString(8, admission.getProgram());
            stmt.setString(9, admission.getMessage());
            stmt.setString(10, admission.getChildName());
            stmt.setString(11, admission.getChildLastname());
            stmt.setDate(12, admission.getChildDob());
            stmt.setString(13, admission.getChildGender());
            stmt.setString(14, admission.getAllergies());
            stmt.setString(15, admission.getMedicalObservations());
            stmt.setString(16, admission.getStatus() != null ? admission.getStatus() : "pending");
            
            stmt.executeUpdate();
        }
    }

    public void update(Admission admission) throws SQLException {
        String sql = "UPDATE admissions SET parent_name=?, parent_lastname=?, email=?, doc_type=?, doc_number=?, phone=?, parent_dob=?, program=?, message=?, child_name=?, child_lastname=?, child_dob=?, child_gender=?, allergies=?, medical_observations=?, status=? WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, admission.getParentName());
            stmt.setString(2, admission.getParentLastname());
            stmt.setString(3, admission.getEmail());
            stmt.setString(4, admission.getDocType());
            stmt.setString(5, admission.getDocNumber());
            stmt.setString(6, admission.getPhone());
            stmt.setDate(7, admission.getParentDob());
            stmt.setString(8, admission.getProgram());
            stmt.setString(9, admission.getMessage());
            stmt.setString(10, admission.getChildName());
            stmt.setString(11, admission.getChildLastname());
            stmt.setDate(12, admission.getChildDob());
            stmt.setString(13, admission.getChildGender());
            stmt.setString(14, admission.getAllergies());
            stmt.setString(15, admission.getMedicalObservations());
            stmt.setString(16, admission.getStatus());
            stmt.setInt(17, admission.getId());
            
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM admissions WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
