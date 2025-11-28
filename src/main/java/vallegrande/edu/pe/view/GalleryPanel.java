package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.GaleriaController;
import vallegrande.edu.pe.model.GalleryImage;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.util.List;

public class GalleryPanel extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private GaleriaController controller;

    public GalleryPanel() {
        this.controller = new GaleriaController();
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
        
        JLabel titleLabel = new JLabel("Galería de Fotos");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        JButton newButton = new JButton("Nueva Foto");
        newButton.setBackground(new Color(13, 110, 253));
        newButton.setForeground(Color.WHITE);
        newButton.setFocusPainted(false);
        newButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        newButton.addActionListener(e -> openGalleryDialog(null));

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(newButton, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Imagen", "Título", "Categoría", "Acciones"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(80); // Taller rows for images
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setSelectionBackground(new Color(232, 240, 254));
        table.setSelectionForeground(Color.BLACK);
        
        // Custom Renderers
        table.getColumnModel().getColumn(1).setCellRenderer(new ImageRenderer());
        table.getColumnModel().getColumn(4).setCellRenderer(new ButtonRenderer());
        table.getColumnModel().getColumn(4).setCellEditor(new ButtonEditor(new JCheckBox()));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            List<GalleryImage> list = controller.getAll();
            for (GalleryImage g : list) {
                Object[] row = {
                    g.getId(),
                    g.getImageUrl(), // Renderer will handle this
                    g.getTitle(),
                    g.getCategory(),
                    "Acciones"
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openGalleryDialog(GalleryImage image) {
        GalleryDialog dialog = new GalleryDialog((JFrame) SwingUtilities.getWindowAncestor(this), image);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            loadData();
        }
    }

    private void deleteImage(int id) {
        int confirm = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar esta imagen?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.delete(id);
                loadData();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    class ImageRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel label = new JLabel();
            label.setHorizontalAlignment(JLabel.CENTER);
            if (value != null) {
                // In a real app, load image. Here just a placeholder text/icon
                label.setText("<html><div style='text-align:center'>🖼️<br>" + value.toString() + "</div></html>");
            }
            if (isSelected) label.setBackground(table.getSelectionBackground());
            else label.setBackground(Color.WHITE);
            label.setOpaque(true);
            return label;
        }
    }

    class ButtonRenderer extends JPanel implements TableCellRenderer {
        private JButton editButton = new JButton("✏️");
        private JButton deleteButton = new JButton("🗑️");

        public ButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 20));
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
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 20));
            panel.setBackground(Color.WHITE);
            panel.add(editButton);
            panel.add(deleteButton);

            editButton.addActionListener(e -> {
                fireEditingStopped();
                int id = (int) table.getValueAt(currentRow, 0);
                try {
                    List<GalleryImage> list = controller.getAll();
                    GalleryImage target = list.stream().filter(g -> g.getId() == id).findFirst().orElse(null);
                    if (target != null) openGalleryDialog(target);
                } catch (Exception ex) { ex.printStackTrace(); }
            });

            deleteButton.addActionListener(e -> {
                fireEditingStopped();
                int id = (int) table.getValueAt(currentRow, 0);
                deleteImage(id);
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
