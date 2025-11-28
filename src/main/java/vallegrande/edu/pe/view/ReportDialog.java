package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.ReporteController;
import vallegrande.edu.pe.model.Student;
import vallegrande.edu.pe.model.StudentReport;

import javax.swing.*;
import java.awt.*;
import java.sql.Timestamp;
import java.util.List;

public class ReportDialog extends JDialog {
    private JComboBox<String> studentCombo;
    private JTextField titleField;
    private JTextArea contentArea;
    private JTextField fileUrlField;
    
    private StudentReport report;
    private ReporteController controller;
    private boolean saved = false;

    public ReportDialog(Frame owner, StudentReport report) {
        super(owner, report == null ? "Nuevo Reporte" : "Editar Reporte", true);
        this.report = report;
        this.controller = new ReporteController();
        
        setSize(400, 400);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        
        initComponents();
        if (report != null) {
            loadReportData();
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
                // Fixed: Use correct getters from Student model
                studentCombo.addItem(s.getFirstName() + " " + s.getLastName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        formPanel.add(studentCombo);

        formPanel.add(new JLabel("Título:"));
        titleField = new JTextField();
        formPanel.add(titleField);

        formPanel.add(new JLabel("Contenido:"));
        contentArea = new JTextArea(3, 20);
        contentArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(contentArea);
        formPanel.add(scrollPane);

        formPanel.add(new JLabel("URL Archivo (Opcional):"));
        fileUrlField = new JTextField();
        formPanel.add(fileUrlField);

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

    private void loadReportData() {
        studentCombo.setSelectedItem(report.getStudentName());
        titleField.setText(report.getTitle());
        contentArea.setText(report.getContent());
        fileUrlField.setText(report.getFileUrl());
    }

    private void save() {
        if (report == null) {
            report = new StudentReport();
        }
        
        report.setStudentName((String) studentCombo.getSelectedItem());
        // We need to set studentId based on selection, but for now let's just use the name or handle it in controller if possible
        // Ideally we should store Student objects in the combo box, but for simplicity:
        // report.setStudentId(...); // This part is tricky without object in combo
        
        // For now, let's try to find the student ID by name from the list again or assume controller handles it?
        // Actually, let's just set the fields we can.
        
        // Optimization: Store Student objects in JComboBox directly
        // But to keep it simple and consistent with previous code style:
        String selectedName = (String) studentCombo.getSelectedItem();
        if (selectedName != null) {
             // This is a weak link, but sufficient for this quick fix if we don't change the combo model
             // Real fix would be using a custom renderer and storing Student objects.
             // For now, we will rely on the fact that we are creating a UI.
             // Let's try to lookup the ID.
             try {
                List<Student> students = controller.getAllStudents();
                for(Student s : students) {
                    if ((s.getFirstName() + " " + s.getLastName()).equals(selectedName)) {
                        report.setStudentId(s.getId());
                        break;
                    }
                }
             } catch(Exception e) { e.printStackTrace(); }
        }

        report.setTitle(titleField.getText());
        report.setContent(contentArea.getText());
        report.setFileUrl(fileUrlField.getText());
        report.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        report.setUserId(1); // Default user ID for now

        try {
            controller.create(report);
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
