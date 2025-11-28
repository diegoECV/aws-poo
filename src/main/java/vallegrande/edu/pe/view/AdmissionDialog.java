package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.AdmisionController;
import vallegrande.edu.pe.model.Admission;

import javax.swing.*;
import java.awt.*;

public class AdmissionDialog extends JDialog {
    private JTextField parentNameField;
    private JTextField parentLastnameField;
    private JTextField emailField;
    private JTextField childNameField;
    private JTextField childLastnameField;
    private JComboBox<String> programCombo;
    private JComboBox<String> statusCombo;
    
    private Admission admission;
    private AdmisionController controller;
    private boolean saved = false;

    public AdmissionDialog(Frame owner, Admission admission) {
        super(owner, admission == null ? "Nueva Admisión" : "Editar Admisión", true);
        this.admission = admission;
        this.controller = new AdmisionController();
        
        setSize(400, 500);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        
        initComponents();
        if (admission != null) {
            loadAdmissionData();
        }
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Nombre Padre/Tutor:"));
        parentNameField = new JTextField();
        formPanel.add(parentNameField);

        formPanel.add(new JLabel("Apellido Padre/Tutor:"));
        parentLastnameField = new JTextField();
        formPanel.add(parentLastnameField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Nombre Estudiante:"));
        childNameField = new JTextField();
        formPanel.add(childNameField);

        formPanel.add(new JLabel("Apellido Estudiante:"));
        childLastnameField = new JTextField();
        formPanel.add(childLastnameField);

        formPanel.add(new JLabel("Programa:"));
        programCombo = new JComboBox<>(new String[]{"Inicial 3 años", "Inicial 4 años", "Inicial 5 años"});
        formPanel.add(programCombo);

        formPanel.add(new JLabel("Estado:"));
        statusCombo = new JComboBox<>(new String[]{"pending", "accepted", "rejected"});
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

    private void loadAdmissionData() {
        parentNameField.setText(admission.getParentName());
        parentLastnameField.setText(admission.getParentLastname());
        emailField.setText(admission.getEmail());
        childNameField.setText(admission.getChildName());
        childLastnameField.setText(admission.getChildLastname());
        programCombo.setSelectedItem(admission.getProgram());
        statusCombo.setSelectedItem(admission.getStatus());
    }

    private void save() {
        if (admission == null) {
            admission = new Admission();
        }
        
        admission.setParentName(parentNameField.getText());
        admission.setParentLastname(parentLastnameField.getText());
        admission.setEmail(emailField.getText());
        admission.setChildName(childNameField.getText());
        admission.setChildLastname(childLastnameField.getText());
        admission.setProgram((String) programCombo.getSelectedItem());
        admission.setStatus((String) statusCombo.getSelectedItem());

        try {
            if (admission.getId() == 0) {
                controller.create(admission);
            } else {
                controller.update(admission);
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
