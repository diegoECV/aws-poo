package vallegrande.edu.pe.controller;

import java.util.List;

import javax.swing.JTable;

import vallegrande.edu.pe.model.Student;
import vallegrande.edu.pe.service.StudentService;

public class StudentController {

    private StudentService studentService;

    public StudentController() {
        studentService = new StudentService();
    }

    // Crear
    public void crearStudent(Student student) {
        studentService.crearStudent(student);
    }

    // Obtener
    public List<Student> listarStudent() {
        return studentService.ObtenerStudent();
    }

    // Actualizar
    public void actualizarStudent(Student student) {
        studentService.actualizarStudent(student);
    }

    public void eliminarStudent(int id) {
        studentService.eliminarStudent(id);
    }

    public void generarPDF(JTable tabla) {
        studentService.exportarPDF(tabla);
    }

    public void generarExcel(JTable tabla) {
        studentService.exportarExcel(tabla);
    }

    public void generarCSV(JTable tabla) {
        studentService.exportarCSV(tabla);
    }

}
