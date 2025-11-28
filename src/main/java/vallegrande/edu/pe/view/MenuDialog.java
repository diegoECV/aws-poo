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
        dayCombo.setSelectedItem(menu.getDayOfWeek());
        typeCombo.setSelectedItem(menu.getType());
        descriptionArea.setText(menu.getDescription());
    }

    private void save() {
        if (menu == null) {
            menu = new Menu();
        }
        
        menu.setDayOfWeek((String) dayCombo.getSelectedItem());
        menu.setType((String) typeCombo.getSelectedItem());
        menu.setDescription(descriptionArea.getText());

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
