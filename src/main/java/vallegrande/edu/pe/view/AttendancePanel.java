package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.AttendanceController;
import vallegrande.edu.pe.model.Attendance;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AttendancePanel extends JPanel {
    private AttendanceController attendanceController;
    private JTable attendanceTable;
    private DefaultTableModel tableModel;

    public AttendancePanel() {
        this.attendanceController = new AttendanceController();
        setLayout(new BorderLayout());
        initComponents();
        loadAttendance();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Matrícula", "Fecha", "Estado", "Observaciones", "Acciones"
        }, 0);
        attendanceTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(attendanceTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadAttendance() {
        tableModel.setRowCount(0);
        List<Attendance> attendanceList = attendanceController.getAllAttendances();
        if (attendanceList != null) {
            for (Attendance att : attendanceList) {
                tableModel.addRow(new Object[]{
                        att.getId(),
                        att.getEnrollmentId(),
                        att.getDate(),
                        att.getStatus(),
                        att.getRemarks(),
                        "Ver Detalles"
                });
            }
        }
    }
}
