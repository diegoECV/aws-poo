package vallegrande.edu.pe.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import vallegrande.edu.pe.database.DatabaseConnection;

public class StudentDAO {
    private Connection connection;

    public StudentDAO() {
        try {
            this.connection = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void crearStudent(Student student) {
        // Use 'typeDocument' to match the DDL provided by the user; keep documentNumber
        // as-is.
        String sql = "INSERT INTO students (typeDocument, documentNumber, firstName, lastName, birthDate, gender, allergies, medicalInfo, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, student.getTypeDocument());
            stmt.setString(2, student.getDocumentNumber());
            stmt.setString(3, student.getFirstName());
            stmt.setString(4, student.getLastName());
            stmt.setDate(5, student.getBirthDate());
            stmt.setString(6, student.getGender());
            stmt.setString(7, student.getAllergies());
            stmt.setString(8, student.getMedicalInfo());
            stmt.setString(9, student.getStatus());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Student> listarStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                // Read typeDocument with fallbacks in case DB column name differs (typeDocument
                // / typeDocument / type_document)
                try {
                    student.setTypeDocument(rs.getString("typeDocument"));
                } catch (SQLException ex1) {
                    try {
                        student.setTypeDocument(rs.getString("typeDocument"));
                    } catch (SQLException ex2) {
                        try {
                            student.setTypeDocument(rs.getString("type_document"));
                        } catch (SQLException ex3) {
                            student.setTypeDocument(null);
                        }
                    }
                }
                // documentNumber fallback
                try {
                    student.setDocumentNumber(rs.getString("documentNumber"));
                } catch (SQLException ex) {
                    try {
                        student.setDocumentNumber(rs.getString("document_number"));
                    } catch (SQLException ex2) {
                        student.setDocumentNumber(null);
                    }
                }
                student.setFirstName(rs.getString("firstName"));
                student.setLastName(rs.getString("lastName"));
                student.setBirthDate(rs.getDate("birthDate"));
                student.setGender(rs.getString("gender"));
                student.setAllergies(rs.getString("allergies"));
                student.setMedicalInfo(rs.getString("medicalInfo"));
                student.setStatus(rs.getString("status"));
                student.setCreatedAt(rs.getTimestamp("createdAt"));
                student.setUpdatedAt(rs.getTimestamp("updatedAt"));
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public void actualizarStudent(Student student) {
        String sql = "UPDATE students SET typeDocument = ?, documentNumber = ?, firstName = ?, lastName = ?, birthDate = ?, gender = ?, allergies = ?, medicalInfo = ?, status = ?, updatedAt = NOW() WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, student.getTypeDocument());
            stmt.setString(2, student.getDocumentNumber());
            stmt.setString(3, student.getFirstName());
            stmt.setString(4, student.getLastName());
            stmt.setDate(5, student.getBirthDate());
            stmt.setString(6, student.getGender());
            stmt.setString(7, student.getAllergies());
            stmt.setString(8, student.getMedicalInfo());
            stmt.setString(9, student.getStatus());
            stmt.setInt(10, student.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminarStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
