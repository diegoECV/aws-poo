package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.CourseController;
import vallegrande.edu.pe.model.Course;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CoursesPanel extends JPanel {
    private CourseController courseController;
    private JTable coursesTable;
    private DefaultTableModel tableModel;

    public CoursesPanel() {
        this.courseController = new CourseController();
        setLayout(new BorderLayout());
        initComponents();
        loadCourses();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Programa", "Nombre", "Docente", "Fecha", "Acciones"
        }, 0);
        coursesTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(coursesTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadCourses() {
        tableModel.setRowCount(0);
        List<Course> courses = courseController.getAllCourses();
        if (courses != null) {
            for (Course course : courses) {
                tableModel.addRow(new Object[]{
                        course.getId(),
                        course.getProgramId(),
                        course.getName(),
                        course.getTeacherName(),
                        course.getCreatedAt(),
                        "Ver Detalles"
                });
            }
        }
    }
}
