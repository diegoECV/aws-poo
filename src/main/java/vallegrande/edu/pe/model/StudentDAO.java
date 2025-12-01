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
        String sql = "INSERT INTO students (parent_id, first_name, last_name, dob, gender, allergies, medical_info, parent_id_front, parent_id_back, birth_certificate, student_photo, student_photo_data, student_photo_type) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, student.getParentId());
            stmt.setString(2, student.getFirstName());
            stmt.setString(3, student.getLastName());
            stmt.setDate(4, student.getDob());
            stmt.setString(5, student.getGender());
            stmt.setString(6, student.getAllergies());
            stmt.setString(7, student.getMedicalInfo());
            stmt.setString(8, student.getParentIdFront());
            stmt.setString(9, student.getParentIdBack());
            stmt.setString(10, student.getBirthCertificate());
            stmt.setString(11, student.getStudentPhoto());
            stmt.setBytes(12, student.getStudentPhotoData());
            stmt.setString(13, student.getStudentPhotoType());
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
                student.setParentId(rs.getInt("parent_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setDob(rs.getDate("dob"));
                student.setGender(rs.getString("gender"));
                student.setAllergies(rs.getString("allergies"));
                student.setMedicalInfo(rs.getString("medical_info"));
                student.setParentIdFront(rs.getString("parent_id_front"));
                student.setParentIdBack(rs.getString("parent_id_back"));
                student.setBirthCertificate(rs.getString("birth_certificate"));
                student.setStudentPhoto(rs.getString("student_photo"));
                student.setStudentPhotoData(rs.getBytes("student_photo_data"));
                student.setStudentPhotoType(rs.getString("student_photo_type"));
                student.setCreatedAt(rs.getTimestamp("created_at"));
                student.setUpdatedAt(rs.getTimestamp("updated_at"));
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public void actualizarStudent(Student student) {
        String sql = "UPDATE students SET parent_id = ?, first_name = ?, last_name = ?, dob = ?, gender = ?, allergies = ?, medical_info = ?, parent_id_front = ?, parent_id_back = ?, birth_certificate = ?, student_photo = ?, student_photo_data = ?, student_photo_type = ?, updated_at = NOW() WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, student.getParentId());
            stmt.setString(2, student.getFirstName());
            stmt.setString(3, student.getLastName());
            stmt.setDate(4, student.getDob());
            stmt.setString(5, student.getGender());
            stmt.setString(6, student.getAllergies());
            stmt.setString(7, student.getMedicalInfo());
            stmt.setString(8, student.getParentIdFront());
            stmt.setString(9, student.getParentIdBack());
            stmt.setString(10, student.getBirthCertificate());
            stmt.setString(11, student.getStudentPhoto());
            stmt.setBytes(12, student.getStudentPhotoData());
            stmt.setString(13, student.getStudentPhotoType());
            stmt.setInt(14, student.getId());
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
