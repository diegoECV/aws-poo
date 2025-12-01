package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.SubmissionController;
import vallegrande.edu.pe.model.Submission;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SubmissionsPanel extends JPanel {
    private SubmissionController submissionController;
    private JTable submissionsTable;
    private DefaultTableModel tableModel;

    public SubmissionsPanel() {
        this.submissionController = new SubmissionController();
        setLayout(new BorderLayout());
        initComponents();
        loadSubmissions();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Tarea", "Estudiante", "Fecha Entrega", "Estado", "Nota", "Acciones"
        }, 0);
        submissionsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(submissionsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadSubmissions() {
        tableModel.setRowCount(0);
        List<Submission> submissions = submissionController.getAllSubmissions();
        if (submissions != null) {
            for (Submission sub : submissions) {
                tableModel.addRow(new Object[]{
                        sub.getId(),
                        sub.getAssignmentId(),
                        sub.getStudentId(),
                        sub.getSubmissionDate(),
                        sub.getStatus(),
                        sub.getGrade(),
                        "Ver Detalles"
                });
            }
        }
    }
}
