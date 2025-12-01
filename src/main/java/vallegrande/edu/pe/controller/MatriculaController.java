package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Enrollment;
import vallegrande.edu.pe.model.Program;
import vallegrande.edu.pe.model.Student;
import vallegrande.edu.pe.service.EnrollmentService;
import vallegrande.edu.pe.service.ProgramService;
import vallegrande.edu.pe.service.StudentService;

import java.util.List;

public class MatriculaController {
    private final EnrollmentService enrollmentService;
    private final StudentService studentService;
    private final ProgramService programService;

    public MatriculaController() {
        this.enrollmentService = new EnrollmentService();
        this.studentService = new StudentService();
        this.programService = new ProgramService();
    }

    public List<Enrollment> getAll() {
        try {
            return enrollmentService.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Student> getAllStudents() {
        try {
            return studentService.ObtenerStudent();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Program> getAllPrograms() {
        try {
            return programService.getAllPrograms();
        } catch (Exception e) {
            // TODO: Reemplazar por un logger robusto
            e.printStackTrace();
            return List.of();
        }
    }

    public void create(Enrollment enrollment) {
        try {
            enrollmentService.create(enrollment);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear matrícula: " + e.getMessage());
        }
    }

    public void update(Enrollment enrollment) {
        try {
            enrollmentService.update(enrollment);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al actualizar matrícula: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try {
            enrollmentService.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar matrícula: " + e.getMessage());
        }
    }
}
