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
    private JDateChooser birthDateChooser;
    private JComboBox<String> genderCombo;
    private JComboBox<String> typeDocumentCombo;
    private JTextField allergiesField;
    private JTextField documentNumberField;
    private JTextArea medicalInfoArea;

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

        // removed Parent ID field (not present in simplified schema)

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
        form.add(new JLabel("Tipo Documento:"), gbc);
        typeDocumentCombo = new JComboBox<>(new String[] { "CNE", "DNI" });
        gbc.gridx = 1;
        form.add(typeDocumentCombo, gbc);
        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("Nro. Documento:"), gbc);
        documentNumberField = new JTextField();
        gbc.gridx = 1;
        form.add(documentNumberField, gbc);
        y++;

        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("Fecha de Nac. (YYYY-MM-DD):"), gbc);
        birthDateChooser = new JDateChooser();
        birthDateChooser.setDateFormatString("yyyy-MM-dd");
        gbc.gridx = 1;
        form.add(birthDateChooser, gbc);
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
        firstNameField.setText(student.getFirstName());
        lastNameField.setText(student.getLastName());
        typeDocumentCombo.setSelectedItem(student.getTypeDocument() != null ? student.getTypeDocument() : "DNI");
        documentNumberField.setText(student.getDocumentNumber() != null ? student.getDocumentNumber() : "");
        if (student.getBirthDate() != null) {
            java.util.Date d = new java.util.Date(student.getBirthDate().getTime());
            birthDateChooser.setDate(d);
        }
        genderCombo.setSelectedItem(student.getGender() != null ? student.getGender() : "M");
        allergiesField.setText(student.getAllergies());
        medicalInfoArea.setText(student.getMedicalInfo());
        // status is managed automatically (default 'A') — not shown in form
    }

    private void onSave() {
        try {
            if (student == null)
                student = new Student();
            // Validaciones
            String fName = firstNameField.getText().trim();
            String lName = lastNameField.getText().trim();
            java.util.Date bd = birthDateChooser.getDate();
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
            // document number validation
            String docNum = documentNumberField.getText().trim();
            if (docNum.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El número de documento es obligatorio.", "Validación",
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

            student.setFirstName(fName);
            student.setLastName(lName);
            student.setTypeDocument((String) typeDocumentCombo.getSelectedItem());
            student.setDocumentNumber(documentNumberField.getText().trim());
            student.setBirthDate(new Date(bd.getTime()));
            student.setGender((String) genderCombo.getSelectedItem());
            student.setAllergies(allergiesField.getText().trim());
            student.setMedicalInfo(medicalInfoArea.getText().trim());
            // Convert human-readable selection to DB char ('A'/'I') to avoid Data truncated
            // errors
            // status is set automatically to 'A' (activo)
            student.setStatus("A");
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
