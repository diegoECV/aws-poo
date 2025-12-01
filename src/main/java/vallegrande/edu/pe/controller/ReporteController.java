package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Student;
import vallegrande.edu.pe.model.StudentReport;
import vallegrande.edu.pe.service.ReportService;
import vallegrande.edu.pe.service.StudentService;

import java.util.List;

public class ReporteController {
    private final ReportService reportService;
    private final StudentService studentService;

    public ReporteController() {
        this.reportService = new ReportService();
        this.studentService = new StudentService();
    }

    public List<StudentReport> getAll() {
        try {
            return reportService.getAll();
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

    public void create(StudentReport report) {
        try {
            reportService.create(report);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear reporte: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try {
            reportService.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar reporte: " + e.getMessage());
        }
    }
}
