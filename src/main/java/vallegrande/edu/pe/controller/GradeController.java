package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Grade;
import vallegrande.edu.pe.service.GradeService;
import java.util.List;

public class GradeController {
    private GradeService gradeService;

    public GradeController() {
        this.gradeService = new GradeService();
    }

    public void createGrade(Grade grade) {
        gradeService.createGrade(grade);
    }

    public Grade getGradeById(int id) {
        return gradeService.getGradeById(id);
    }

    public List<Grade> getAllGrades() {
        return gradeService.getAllGrades();
    }

    public void updateGrade(Grade grade) {
        gradeService.updateGrade(grade);
    }

    public void deleteGrade(int id) {
        gradeService.deleteGrade(id);
    }
}
