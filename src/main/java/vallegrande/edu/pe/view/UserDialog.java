package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.UsuarioController;
import vallegrande.edu.pe.model.User;

import javax.swing.*;
import java.awt.*;

public class UserDialog extends JDialog {
    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;
    private JTextField phoneField;
    private JCheckBox adminCheck;
    private JCheckBox activeCheck;
    
    private User user;
    private UsuarioController controller;
    private boolean saved = false;

    public UserDialog(Frame owner, User user) {
        super(owner, user == null ? "Nuevo Usuario" : "Editar Usuario", true);
        this.user = user;
        this.controller = new UsuarioController();
        
        setSize(400, 450);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        
        initComponents();
        if (user != null) {
            loadUserData();
        }
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Nombre:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Contraseña:"));
        passwordField = new JPasswordField();
        formPanel.add(passwordField);

        formPanel.add(new JLabel("Rol:"));
        roleCombo = new JComboBox<>(new String[]{"padre", "madre", "tutor", "staff", "admin"});
        formPanel.add(roleCombo);

        formPanel.add(new JLabel("Teléfono:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Es Admin:"));
        adminCheck = new JCheckBox();
        formPanel.add(adminCheck);

        formPanel.add(new JLabel("Activo:"));
        activeCheck = new JCheckBox();
        activeCheck.setSelected(true);
        formPanel.add(activeCheck);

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

    private void loadUserData() {
        nameField.setText(user.getName());
        emailField.setText(user.getEmail());
        passwordField.setText(user.getPassword()); // Usually don't show password, but for simple CRUD
        roleCombo.setSelectedItem(user.getRole());
        phoneField.setText(user.getPhone());
        adminCheck.setSelected(user.isAdmin());
        activeCheck.setSelected(user.isActive());
    }

    private void save() {
        if (user == null) {
            user = new User();
        }
        
        user.setName(nameField.getText());
        user.setEmail(emailField.getText());
        user.setPassword(new String(passwordField.getPassword()));
        user.setRole((String) roleCombo.getSelectedItem());
        user.setPhone(phoneField.getText());
        user.setAdmin(adminCheck.isSelected());
        user.setActive(activeCheck.isSelected());

        try {
            if (user.getId() == 0) {
                controller.create(user);
            } else {
                controller.update(user);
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
