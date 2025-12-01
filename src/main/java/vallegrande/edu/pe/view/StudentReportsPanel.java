package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.StudentReportController;
import vallegrande.edu.pe.model.StudentReport;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentReportsPanel extends JPanel {
    private StudentReportController studentReportController;
    private JTable reportsTable;
    private DefaultTableModel tableModel;

    public StudentReportsPanel() {
        this.studentReportController = new StudentReportController();
        setLayout(new BorderLayout());
        initComponents();
        loadReports();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Estudiante", "Usuario", "Título", "Archivo", "Fecha", "Acciones"
        }, 0);
        reportsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(reportsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadReports() {
        tableModel.setRowCount(0);
        List<StudentReport> reports = studentReportController.getAllStudentReports();
        if (reports != null) {
            for (StudentReport report : reports) {
                tableModel.addRow(new Object[]{
                        report.getId(),
                        report.getStudentId(),
                        report.getUserId(),
                        report.getTitle(),
                        report.getFileUrl(),
                        report.getCreatedAt(),
                        "Ver Detalles"
                });
            }
        }
    }
}
