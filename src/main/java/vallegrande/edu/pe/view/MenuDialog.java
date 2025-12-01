package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.MenuController;
import vallegrande.edu.pe.model.Menu;

import javax.swing.*;
import java.awt.*;

public class MenuDialog extends JDialog {
    private JComboBox<String> dayCombo;
    private JComboBox<String> typeCombo;
    private JTextArea descriptionArea;
    
    private Menu menu;
    private MenuController controller;
    private boolean saved = false;

    public MenuDialog(Frame owner, Menu menu) {
        super(owner, menu == null ? "Agregar Menú" : "Editar Menú", true);
        this.menu = menu;
        this.controller = new MenuController();
        
        setSize(400, 300);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        
        initComponents();
        if (menu != null) {
            loadMenuData();
        }
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Día:"));
        String[] days = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};
        dayCombo = new JComboBox<>(days);
        formPanel.add(dayCombo);

        formPanel.add(new JLabel("Tipo:"));
        String[] types = {"ALMUERZO", "REFRIGERIO"};
        typeCombo = new JComboBox<>(types);
        formPanel.add(typeCombo);

        formPanel.add(new JLabel("Descripción:"));
        descriptionArea = new JTextArea(3, 20);
        formPanel.add(new JScrollPane(descriptionArea));

        add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Guardar");
        saveButton.setBackground(new Color(13, 110, 253));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> save());
        
        JButton cancelButton = new JButton("Cancelar");
        cancelButton.addActionListener(e -> dispose());
        
        JButton deleteButton = new JButton("Eliminar");
        deleteButton.setForeground(Color.RED);
        deleteButton.addActionListener(e -> delete());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        if (menu != null) buttonPanel.add(deleteButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadMenuData() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("EEEE", new java.util.Locale("es", "ES"));
        String dayStr = sdf.format(menu.getDate());
        dayCombo.setSelectedItem(dayStr);
        typeCombo.setSelectedItem(menu.getType());
        descriptionArea.setText(menu.getMealDescription());
    }

    private void save() {
        if (menu == null) {
            menu = new Menu();
        }
        // Convert selected day to java.sql.Date (assume current week)
        String selectedDay = (String) dayCombo.getSelectedItem();
        java.util.Calendar cal = java.util.Calendar.getInstance();
        int dayOfWeek = switch (selectedDay) {
            case "Lunes" -> java.util.Calendar.MONDAY;
            case "Martes" -> java.util.Calendar.TUESDAY;
            case "Miércoles" -> java.util.Calendar.WEDNESDAY;
            case "Jueves" -> java.util.Calendar.THURSDAY;
            case "Viernes" -> java.util.Calendar.FRIDAY;
            default -> java.util.Calendar.MONDAY;
        };
        cal.set(java.util.Calendar.DAY_OF_WEEK, dayOfWeek);
        java.sql.Date sqlDate = new java.sql.Date(cal.getTimeInMillis());
        menu.setDate(sqlDate);
        String tipo = (String) typeCombo.getSelectedItem();
        // Map UI value to ENUM value
        if ("ALMUERZO".equalsIgnoreCase(tipo)) {
            menu.setType("lunch");
        } else if ("REFRIGERIO".equalsIgnoreCase(tipo)) {
            menu.setType("snack");
        } else {
            menu.setType("lunch"); // default
        }
        menu.setMealDescription(descriptionArea.getText());

        try {
            if (menu.getId() == 0) {
                controller.create(menu);
            } else {
                controller.update(menu);
            }
            saved = true;
            dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void delete() {
        int confirm = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar este menú?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.delete(menu.getId());
                saved = true;
                dispose();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public boolean isSaved() {
        return saved;
    }
}
