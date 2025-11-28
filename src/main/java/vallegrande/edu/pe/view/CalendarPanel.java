package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.CalendarioController;
import vallegrande.edu.pe.model.Event;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.util.List;

public class CalendarPanel extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private CalendarioController controller;

    public CalendarPanel() {
        this.controller = new CalendarioController();
        setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Gestión de Eventos");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerPanel.add(titleLabel, BorderLayout.WEST);
        
        JButton addButton = new JButton("Nuevo Evento");
        addButton.setBackground(new Color(13, 110, 253));
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> openEventDialog(null));
        headerPanel.add(addButton, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Table
        String[] columnNames = {"ID", "Título", "Fecha Inicio", "Fecha Fin", "Ubicación", "Tipo", "Estado", "Acciones"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7;
            }
        };
        
        table = new JTable(tableModel);
        table.setRowHeight(40);
        
        // Setup Actions Column
        table.getColumnModel().getColumn(7).setCellRenderer(new ButtonRenderer());
        table.getColumnModel().getColumn(7).setCellEditor(new ButtonEditor(new JCheckBox()));
        
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        
        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Event> events = controller.getAll();
        for (Event e : events) {
            Object[] row = {
                e.getId(),
                e.getTitle(),
                e.getStartDate(),
                e.getEndDate(),
                e.getLocation(),
                e.getType(),
                e.getStatus(),
                "Acciones"
            };
            tableModel.addRow(row);
        }
    }

    private void openEventDialog(Event event) {
        EventDialog dialog = new EventDialog((Frame) SwingUtilities.getWindowAncestor(this), event);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            loadData();
        }
    }

    private void deleteEvent(int id) {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Estás seguro de eliminar este evento?", 
            "Confirmar Eliminación", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.delete(id);
                loadData();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
            }
        }
    }

    // Custom Renderer for Buttons
    class ButtonRenderer extends JPanel implements TableCellRenderer {
        private JButton editButton;
        private JButton deleteButton;

        public ButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
            setOpaque(true);
            
            editButton = new JButton("Editar");
            editButton.setBackground(new Color(255, 193, 7));
            
            deleteButton = new JButton("Eliminar");
            deleteButton.setBackground(new Color(220, 53, 69));
            deleteButton.setForeground(Color.WHITE);
            
            add(editButton);
            add(deleteButton);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            if (isSelected) {
                setBackground(table.getSelectionBackground());
            } else {
                setBackground(table.getBackground());
            }
            return this;
        }
    }

    // Custom Editor for Buttons
    class ButtonEditor extends DefaultCellEditor {
        private JPanel panel;
        private JButton editButton;
        private JButton deleteButton;
        private int currentRow;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
            
            editButton = new JButton("Editar");
            editButton.setBackground(new Color(255, 193, 7));
            editButton.addActionListener(e -> {
                fireEditingStopped();
                int id = (int) table.getValueAt(currentRow, 0);
                Event event = controller.getAll().stream()
                    .filter(ev -> ev.getId() == id)
                    .findFirst()
                    .orElse(null);
                if (event != null) {
                    openEventDialog(event);
                }
            });
            
            deleteButton = new JButton("Eliminar");
            deleteButton.setBackground(new Color(220, 53, 69));
            deleteButton.setForeground(Color.WHITE);
            deleteButton.addActionListener(e -> {
                fireEditingStopped();
                int id = (int) table.getValueAt(currentRow, 0);
                deleteEvent(id);
            });
            
            panel.add(editButton);
            panel.add(deleteButton);
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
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
