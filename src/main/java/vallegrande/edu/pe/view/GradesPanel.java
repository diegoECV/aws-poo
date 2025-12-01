package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.GradeController;
import vallegrande.edu.pe.model.Grade;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class GradesPanel extends JPanel {
    private GradeController gradeController;
    private JTable gradesTable;
    private DefaultTableModel tableModel;

    public GradesPanel() {
        this.gradeController = new GradeController();
        setLayout(new BorderLayout());
        initComponents();
        loadGrades();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Matrícula", "Curso", "Periodo", "Nota", "Comentarios", "Acciones"
        }, 0);
        gradesTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(gradesTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadGrades() {
        tableModel.setRowCount(0);
        List<Grade> grades = gradeController.getAllGrades();
        if (grades != null) {
            for (Grade grade : grades) {
                tableModel.addRow(new Object[]{
                        grade.getId(),
                        grade.getEnrollmentId(),
                        grade.getCourseId(),
                        grade.getPeriod(),
                        grade.getGrade(),
                        grade.getComments(),
                        "Ver Detalles"
                });
            }
        }
    }
}
