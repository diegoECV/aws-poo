package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.MatriculaController;
import vallegrande.edu.pe.model.Enrollment;
import vallegrande.edu.pe.model.Admission;
import vallegrande.edu.pe.model.Student;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class EnrollmentDialog extends JDialog {
    private JComboBox<String> studentCombo;
    private JComboBox<String> programCombo;
    private JComboBox<String> statusCombo;
    
    private Enrollment enrollment;
    private MatriculaController controller;
    private boolean saved = false;

    public EnrollmentDialog(Frame owner, Enrollment enrollment) {
        super(owner, enrollment == null ? "Nueva Matrícula" : "Editar Matrícula", true);
        this.enrollment = enrollment;
        this.controller = new MatriculaController();
        
        setSize(400, 300);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        
        initComponents();
        if (enrollment != null) {
            loadEnrollmentData();
        }
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Estudiante:"));
        studentCombo = new JComboBox<>();
        // Load students from controller
        try {
            List<Student> students = controller.getAllStudents();
            for (Student s : students) {
                studentCombo.addItem(s.getFirstName() + " " + s.getLastName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        formPanel.add(studentCombo);

        formPanel.add(new JLabel("Programa:"));
        programCombo = new JComboBox<>(new String[]{"Inicial 3 años", "Inicial 4 años", "Inicial 5 años"});
        formPanel.add(programCombo);

        formPanel.add(new JLabel("Estado:"));
        statusCombo = new JComboBox<>(new String[]{"active", "inactive", "completed"});
        formPanel.add(statusCombo);

        add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Guardar");
        saveButton.setBackground(new Color(13, 110, 253));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> save());
        
        JButton cancelButton = new JButton("Cancelar");
        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadEnrollmentData() {
        studentCombo.setSelectedItem(enrollment.getStudentName());
        programCombo.setSelectedItem(enrollment.getProgramName());
        statusCombo.setSelectedItem(enrollment.getStatus());
    }

    private void save() {
        if (enrollment == null) {
            enrollment = new Enrollment();
        }
        
        enrollment.setStudentName((String) studentCombo.getSelectedItem());
        enrollment.setProgramName((String) programCombo.getSelectedItem());
        enrollment.setStatus((String) statusCombo.getSelectedItem());
        enrollment.setCreatedAt(new java.sql.Timestamp(System.currentTimeMillis())); // Set current date for new/update

        try {
            if (enrollment.getId() == 0) {
                controller.create(enrollment);
            } else {
                controller.update(enrollment);
            }
            saved = true;
            dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isSaved() {
        return saved;
    }
}
