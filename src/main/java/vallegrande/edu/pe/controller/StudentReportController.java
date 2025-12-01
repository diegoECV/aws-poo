package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.StudentReport;
import vallegrande.edu.pe.service.StudentReportService;
import java.util.List;

public class StudentReportController {
    private StudentReportService studentReportService;

    public StudentReportController() {
        this.studentReportService = new StudentReportService();
    }

    public void createStudentReport(StudentReport report) {
        studentReportService.createStudentReport(report);
    }

    public StudentReport getStudentReportById(int id) {
        return studentReportService.getStudentReportById(id);
    }

    public List<StudentReport> getAllStudentReports() {
        return studentReportService.getAllStudentReports();
    }

    public void updateStudentReport(StudentReport report) {
        studentReportService.updateStudentReport(report);
    }

    public void deleteStudentReport(int id) {
        studentReportService.deleteStudentReport(id);
    }
}
