package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.ProgramController;
import vallegrande.edu.pe.model.Program;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProgramsPanel extends JPanel {
    private ProgramController programController;
    private JTable programsTable;
    private DefaultTableModel tableModel;

    public ProgramsPanel() {
        this.programController = new ProgramController();
        setLayout(new BorderLayout());
        initComponents();
        loadPrograms();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Nombre", "Descripción", "Edad", "Año", "Inscripción", "Mensualidad", "Cupo", "Activo", "Fecha", "Acciones"
        }, 0);
        programsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(programsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadPrograms() {
        tableModel.setRowCount(0);
        List<Program> programs = null;
        try {
            programs = programController.getAllPrograms();
        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar programas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        if (programs != null) {
            for (Program program : programs) {
                tableModel.addRow(new Object[]{
                        program.getId(),
                        program.getName(),
                        program.getDescription(),
                        program.getAgeRange(),
                        program.getAcademicYear(),
                        program.getRegistrationFee(),
                        program.getMonthlyFee(),
                        program.getCapacity(),
                        program.isActive(),
                        program.getCreatedAt(),
                        "Ver Detalles"
                });
            }
        }
    }
}
