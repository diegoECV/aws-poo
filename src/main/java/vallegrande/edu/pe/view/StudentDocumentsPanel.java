package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.StudentDocumentController;
import vallegrande.edu.pe.model.StudentDocument;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentDocumentsPanel extends JPanel {
    private StudentDocumentController studentDocumentController;
    private JTable documentsTable;
    private DefaultTableModel tableModel;

    public StudentDocumentsPanel() {
        this.studentDocumentController = new StudentDocumentController();
        setLayout(new BorderLayout());
        initComponents();
        loadDocuments();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Estudiante", "Título", "Tipo", "Fecha", "Acciones"
        }, 0);
        documentsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(documentsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadDocuments() {
        tableModel.setRowCount(0);
        List<StudentDocument> documents = studentDocumentController.getAllStudentDocuments();
        if (documents != null) {
            for (StudentDocument doc : documents) {
                tableModel.addRow(new Object[]{
                        doc.getId(),
                        doc.getStudentId(),
                        doc.getTitle(),
                        doc.getDocumentType(),
                        doc.getUploadDate(),
                        "Ver Detalles"
                });
            }
        }
    }
}
