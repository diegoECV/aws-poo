package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.ClassScheduleController;
import vallegrande.edu.pe.model.ClassSchedule;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClassSchedulePanel extends JPanel {
    private ClassScheduleController classScheduleController;
    private JTable scheduleTable;
    private DefaultTableModel tableModel;

    public ClassSchedulePanel() {
        this.classScheduleController = new ClassScheduleController();
        setLayout(new BorderLayout());
        initComponents();
        loadSchedules();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Curso", "Día", "Inicio", "Fin", "Aula", "Acciones"
        }, 0);
        scheduleTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(scheduleTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadSchedules() {
        tableModel.setRowCount(0);
        List<ClassSchedule> schedules = classScheduleController.getAllClassSchedules();
        if (schedules != null) {
            for (ClassSchedule sch : schedules) {
                tableModel.addRow(new Object[]{
                        sch.getId(),
                        sch.getCourseId(),
                        sch.getDayOfWeek(),
                        sch.getStartTime(),
                        sch.getEndTime(),
                        sch.getRoom(),
                        "Ver Detalles"
                });
            }
        }
    }
}
