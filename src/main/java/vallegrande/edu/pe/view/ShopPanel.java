package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.TiendaController;
import vallegrande.edu.pe.model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class ShopPanel extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private TiendaController controller;

    public ShopPanel() {
        this.controller = new TiendaController();
        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 250));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();
        loadData();
    }

    private void initComponents() {
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(248, 249, 250));
        
        JLabel titleLabel = new JLabel("Productos de la Tienda");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        JButton newButton = new JButton("Nuevo Producto");
        newButton.setBackground(new Color(13, 110, 253));
        newButton.setForeground(Color.WHITE);
        newButton.setFocusPainted(false);
        newButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        newButton.addActionListener(e -> openProductDialog(null));

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(newButton, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Producto", "Categoría", "Precio", "Stock", "Acciones"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(60);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setSelectionBackground(new Color(232, 240, 254));
        table.setSelectionForeground(Color.BLACK);
        
        // Custom Renderers
        table.getColumnModel().getColumn(1).setCellRenderer(new ProductRenderer());
        table.getColumnModel().getColumn(5).setCellRenderer(new ButtonRenderer());
        table.getColumnModel().getColumn(5).setCellEditor(new ButtonEditor(new JCheckBox()));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            List<Product> list = controller.getAll();
            for (Product p : list) {
                Object[] row = {
                    p.getId(),
                    p, // Pass full object to renderer
                    p.getCategory(),
                    "S/. " + p.getPrice(),
                    p.getStock() + " un.",
                    "Acciones"
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openProductDialog(Product product) {
        ProductDialog dialog = new ProductDialog((JFrame) SwingUtilities.getWindowAncestor(this), product);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            loadData();
        }
    }

    private void deleteProduct(int id) {
        int confirm = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar este producto?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.delete(id);
                loadData();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    class ProductRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            if (value instanceof Product) {
                Product p = (Product) value;
                JPanel panel = new JPanel(new BorderLayout(10, 0));
                panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
                if (isSelected) panel.setBackground(table.getSelectionBackground());
                else panel.setBackground(Color.WHITE);

                JLabel iconLabel = new JLabel("📦"); // Placeholder icon
                iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 24));
                
                JPanel textPanel = new JPanel(new GridLayout(2, 1));
                textPanel.setOpaque(false);
                
                JLabel nameLabel = new JLabel(p.getName());
                nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
                
                JLabel descLabel = new JLabel(p.getDescription());
                descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                descLabel.setForeground(Color.GRAY);
                
                textPanel.add(nameLabel);
                textPanel.add(descLabel);
                
                panel.add(iconLabel, BorderLayout.WEST);
                panel.add(textPanel, BorderLayout.CENTER);
                
                return panel;
            }
            return super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        }
    }

    class ButtonRenderer extends JPanel implements TableCellRenderer {
        private JButton editButton = new JButton("✏️");
        private JButton deleteButton = new JButton("🗑️");

        public ButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 10));
            setOpaque(true);
            setBackground(Color.WHITE);
            add(editButton);
            add(deleteButton);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            if (isSelected) setBackground(table.getSelectionBackground());
            else setBackground(Color.WHITE);
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        private JPanel panel;
        private JButton editButton = new JButton("✏️");
        private JButton deleteButton = new JButton("🗑️");
        private int currentRow;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 10));
            panel.setBackground(Color.WHITE);
            panel.add(editButton);
            panel.add(deleteButton);

            editButton.addActionListener(e -> {
                fireEditingStopped();
                int id = (int) table.getValueAt(currentRow, 0);
                try {
                    List<Product> list = controller.getAll();
                    Product target = list.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
                    if (target != null) openProductDialog(target);
                } catch (Exception ex) { ex.printStackTrace(); }
            });

            deleteButton.addActionListener(e -> {
                fireEditingStopped();
                int id = (int) table.getValueAt(currentRow, 0);
                deleteProduct(id);
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            currentRow = row;
            panel.setBackground(table.getSelectionBackground());
            return panel;
        }

        @Override
        public Object getCellEditorValue() {
            return "";
        }
    }
}
