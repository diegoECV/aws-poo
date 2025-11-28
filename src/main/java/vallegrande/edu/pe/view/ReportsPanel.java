package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.ReporteController;
import vallegrande.edu.pe.model.StudentReport;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.util.List;

public class ReportsPanel extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private ReporteController controller;

    public ReportsPanel() {
        this.controller = new ReporteController();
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
        
        JLabel titleLabel = new JLabel("Reportes Académicos");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        JButton newButton = new JButton("Subir Reporte");
        newButton.setBackground(new Color(13, 110, 253));
        newButton.setForeground(Color.WHITE);
        newButton.setFocusPainted(false);
        newButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        newButton.addActionListener(e -> openReportDialog());

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(newButton, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Estudiante", "Título", "Fecha", "Acciones"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4; // Only Actions column is editable
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(40);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setSelectionBackground(new Color(232, 240, 254));
        table.setSelectionForeground(Color.BLACK);
        
        // Custom Renderer/Editor for Actions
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
            List<StudentReport> list = controller.getAll();
            for (StudentReport r : list) {
                Object[] row = {
                    r.getId(),
                    r.getStudentName(),
                    r.getTitle(),
                    r.getCreatedAt(),
                    "Acciones"
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openReportDialog() {
        openReportDialog(null);
    }

    private void openReportDialog(StudentReport report) {
        ReportDialog dialog = new ReportDialog((JFrame) SwingUtilities.getWindowAncestor(this), report);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            loadData();
        }
    }

    private void deleteReport(int id) {
        int confirm = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar este reporte?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.delete(id);
                loadData();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    class ButtonRenderer extends JPanel implements TableCellRenderer {
        private JButton viewButton = new JButton("👁️");
        private JButton deleteButton = new JButton("🗑️");

        public ButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
            setOpaque(true);
            setBackground(Color.WHITE);
            add(viewButton);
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
        private JButton viewButton = new JButton("👁️");
        private JButton deleteButton = new JButton("🗑️");
        private int currentRow;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
            panel.setBackground(Color.WHITE);
            panel.add(viewButton);
            panel.add(deleteButton);

            viewButton.addActionListener(e -> {
                fireEditingStopped();
                JOptionPane.showMessageDialog(panel, "Ver reporte no implementado aún.");
            });

            deleteButton.addActionListener(e -> {
                fireEditingStopped();
                int id = (int) table.getValueAt(currentRow, 0);
                deleteReport(id);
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
