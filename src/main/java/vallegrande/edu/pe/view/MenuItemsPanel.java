package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.MenuItemController;
import vallegrande.edu.pe.model.MenuItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MenuItemsPanel extends JPanel {
    private MenuItemController menuItemController;
    private JTable menuItemsTable;
    private DefaultTableModel tableModel;

    public MenuItemsPanel() {
        this.menuItemController = new MenuItemController();
        setLayout(new BorderLayout());
        initComponents();
        loadMenuItems();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Día", "Tipo", "Descripción", "Fecha", "Acciones"
        }, 0);
        menuItemsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(menuItemsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadMenuItems() {
        tableModel.setRowCount(0);
        List<MenuItem> items = menuItemController.getAllMenuItems();
        if (items != null) {
            for (MenuItem item : items) {
                tableModel.addRow(new Object[]{
                        item.getId(),
                        item.getDay(),
                        item.getType(),
                        item.getMealDescription(),
                        item.getCreatedAt(),
                        "Ver Detalles"
                });
            }
        }
    }
}
