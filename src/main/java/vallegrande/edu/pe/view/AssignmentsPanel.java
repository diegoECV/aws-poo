package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.AssignmentController;
import vallegrande.edu.pe.model.Assignment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AssignmentsPanel extends JPanel {
    private AssignmentController assignmentController;
    private JTable assignmentsTable;
    private DefaultTableModel tableModel;

    public AssignmentsPanel() {
        this.assignmentController = new AssignmentController();
        setLayout(new BorderLayout());
        initComponents();
        loadAssignments();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Curso", "Título", "Descripción", "Vencimiento", "Acciones"
        }, 0);
        assignmentsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(assignmentsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadAssignments() {
        tableModel.setRowCount(0);
        List<Assignment> assignments = assignmentController.getAllAssignments();
        if (assignments != null) {
            for (Assignment asg : assignments) {
                tableModel.addRow(new Object[]{
                        asg.getId(),
                        asg.getCourseId(),
                        asg.getTitle(),
                        asg.getDescription(),
                        asg.getDueDate(),
                        "Ver Detalles"
                });
            }
        }
    }
}
