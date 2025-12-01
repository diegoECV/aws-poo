package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.StudentController;
import vallegrande.edu.pe.model.Student;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class StudentFormDialog extends JDialog {
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JDateChooser dobChooser;
    private JComboBox<String> genderCombo;
    private JTextField allergiesField;
    private JTextArea medicalInfoArea;
    private JTextField parentIdField;

    private JButton saveButton;
    private JButton cancelButton;

    private Student student;
    private StudentController controller;
    private boolean saved = false;

    public StudentFormDialog(Frame owner, Student student) {
        super(owner, true);
        this.student = student;
        this.controller = new StudentController();
        setTitle("Registro de estudiantes");
        setSize(520, 560);
        setLocationRelativeTo(owner);
        initComponents();
        if (student != null)
            loadData();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Registro de estudiantes"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;

        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("ID Padre/Madre:"), gbc);
        parentIdField = new JTextField();
        gbc.gridx = 1;
        form.add(parentIdField, gbc);
        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("Nombre:"), gbc);
        firstNameField = new JTextField();
        gbc.gridx = 1;
        form.add(firstNameField, gbc);
        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("Apellido:"), gbc);
        lastNameField = new JTextField();
        gbc.gridx = 1;
        form.add(lastNameField, gbc);
        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("Fecha de Nac. (YYYY-MM-DD):"), gbc);
        dobChooser = new JDateChooser();
        dobChooser.setDateFormatString("yyyy-MM-dd");
        gbc.gridx = 1;
        form.add(dobChooser, gbc);
        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("Género:"), gbc);
        genderCombo = new JComboBox<>(new String[] { "M", "F", "Otro" });
        gbc.gridx = 1;
        form.add(genderCombo, gbc);
        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("Alergias:"), gbc);
        allergiesField = new JTextField();
        gbc.gridx = 1;
        form.add(allergiesField, gbc);
        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.anchor = GridBagConstraints.NORTH;
        form.add(new JLabel("Info Médica:"), gbc);
        medicalInfoArea = new JTextArea(5, 20);
        JScrollPane sp = new JScrollPane(medicalInfoArea);
        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        form.add(sp, gbc);
        y++;

        panel.add(form, BorderLayout.CENTER);

        // Buttons panel (instantiate buttons to avoid NPE)
        JPanel buttons = new JPanel();
        saveButton = new JButton("Guardar");
        cancelButton = new JButton("Cancelar");
        buttons.add(saveButton);
        buttons.add(cancelButton);
        panel.add(buttons, BorderLayout.SOUTH);

        // Action listeners
        saveButton.addActionListener(e -> onSave());
        cancelButton.addActionListener(e -> dispose());

        setContentPane(panel);
    }

    private void loadData() {
        parentIdField.setText(String.valueOf(student.getParentId()));
        firstNameField.setText(student.getFirstName());
        lastNameField.setText(student.getLastName());
        if (student.getDob() != null) {
            java.util.Date d = new java.util.Date(student.getDob().getTime());
            dobChooser.setDate(d);
        }
        genderCombo.setSelectedItem(student.getGender() != null ? student.getGender() : "M");
        allergiesField.setText(student.getAllergies());
        medicalInfoArea.setText(student.getMedicalInfo());
    }

    private void onSave() {
        try {
            if (student == null)
                student = new Student();
            // Validaciones
            String parentIdStr = parentIdField.getText().trim();
            String fName = firstNameField.getText().trim();
            String lName = lastNameField.getText().trim();
            java.util.Date bd = dobChooser.getDate();
            
            if (parentIdStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El ID del padre/madre es obligatorio.", "Validación",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            int parentId;
            try {
                parentId = Integer.parseInt(parentIdStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "El ID del padre/madre debe ser un número válido.", "Validación",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (fName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre es obligatorio.", "Validación",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (lName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El apellido es obligatorio.", "Validación",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (bd == null) {
                JOptionPane.showMessageDialog(this, "Seleccione una fecha de nacimiento válida.", "Validación",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            // No permitir fecha en el futuro
            java.util.Date today = new java.util.Date();
            if (bd.after(today)) {
                JOptionPane.showMessageDialog(this, "La fecha de nacimiento no puede ser posterior a hoy.",
                        "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            student.setParentId(parentId);
            student.setFirstName(fName);
            student.setLastName(lName);
            student.setDob(new Date(bd.getTime()));
            student.setGender((String) genderCombo.getSelectedItem());
            student.setAllergies(allergiesField.getText().trim());
            student.setMedicalInfo(medicalInfoArea.getText().trim());
            if (student.getId() == 0) {
                controller.crearStudent(student);
                JOptionPane.showMessageDialog(this, "Estudiante creado correctamente.", "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                controller.actualizarStudent(student);
                JOptionPane.showMessageDialog(this, "Estudiante actualizado correctamente.", "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
            }
            saved = true;
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isSaved() {
        return saved;
    }
}
