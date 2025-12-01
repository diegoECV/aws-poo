package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.StudentController;
import vallegrande.edu.pe.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentsPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private StudentController controller;

    public StudentsPanel() {
        this.controller = new StudentController();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Header label
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel title = new JLabel("Registro de Estudiantes");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.add(title, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[] { "ID", "Tipo Doc", "Nro Doc", "Nombre", "Apellido", "Nacimiento", "Género",
                        "Alergias", "Info Médica", "Estado", "Creado", "Actualizado" },
                0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setFillsViewportHeight(true);
        table.setRowHeight(26);
        // Header styling
        table.getTableHeader().setBackground(new Color(10, 48, 87));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton btnNew = new JButton("Nuevo");
        JButton btnEdit = new JButton("Editar");
        JButton btnDelete = new JButton("Eliminar");
        JButton btnRefresh = new JButton("Refrescar");
        JButton btnPdf = new JButton("Exportar PDF");
        JButton btnCsv = new JButton("Exportar CSV");
        buttons.add(btnNew);
        buttons.add(btnEdit);
        buttons.add(btnDelete);
        buttons.add(btnRefresh);
        buttons.add(btnPdf);
        buttons.add(btnCsv);
        add(buttons, BorderLayout.SOUTH);

        // Apply colored renderer: alternating rows and status-based highlight
        javax.swing.table.TableCellRenderer defaultRenderer = table.getDefaultRenderer(Object.class);
        table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                Component c = (Component) defaultRenderer.getTableCellRendererComponent(table, value, isSelected,
                        hasFocus, row, column);
                // Alternate row color
                if (!isSelected) {
                    if (row % 2 == 0)
                        c.setBackground(new Color(250, 250, 250));
                    else
                        c.setBackground(Color.WHITE);
                } else {
                    c.setBackground(new Color(200, 230, 255));
                }
                // Status coloring (column index 9 -> Estado)
                try {
                    Object statusObj = table.getModel().getValueAt(row, 9);
                    if (statusObj != null) {
                        String st = statusObj.toString();
                        if (st.equalsIgnoreCase("Activo")) {
                            c.setForeground(new Color(34, 139, 34)); // green
                        } else if (st.equalsIgnoreCase("Inactivo")) {
                            c.setForeground(new Color(169, 169, 169)); // dark gray
                        } else {
                            c.setForeground(Color.DARK_GRAY);
                        }
                    } else {
                        c.setForeground(Color.DARK_GRAY);
                    }
                } catch (Exception ex) {
                    c.setForeground(Color.DARK_GRAY);
                }
                return c;
            }
        });

        btnNew.addActionListener(e -> onNew());
        btnEdit.addActionListener(e -> onEdit());
        btnDelete.addActionListener(e -> onDelete());
        btnRefresh.addActionListener(e -> loadData());
        btnPdf.addActionListener(e -> {
            controller.generarPDF(table);
        });
        btnCsv.addActionListener(e -> {
            controller.generarCSV(table);
        });
    }

    private void loadData() {
        model.setRowCount(0);
        try {
            List<Student> list = controller.listarStudent();
            for (Student s : list) {
                // Map DB status char to human readable
                String statusDisplay = s.getStatus();
                if (statusDisplay == null)
                    statusDisplay = "A";
                if (statusDisplay.equalsIgnoreCase("A"))
                    statusDisplay = "Activo";
                else if (statusDisplay.equalsIgnoreCase("I"))
                    statusDisplay = "Inactivo";
                model.addRow(new Object[] { s.getId(), s.getTypeDocument(), s.getDocumentNumber(), s.getFirstName(),
                        s.getLastName(), s.getBirthDate(),
                        s.getGender(), s.getAllergies(), s.getMedicalInfo(), statusDisplay, s.getCreatedAt(),
                        s.getUpdatedAt() });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error cargando estudiantes: " + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onNew() {
        StudentFormDialog dlg = new StudentFormDialog((Frame) SwingUtilities.getWindowAncestor(this), null);
        dlg.setVisible(true);
        if (dlg.isSaved())
            loadData();
    }

    private void onEdit() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante para editar.");
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        try {
            List<Student> list = controller.listarStudent();
            Student target = null;
            for (Student s : list)
                if (s.getId() == id) {
                    target = s;
                    break;
                }
            if (target != null) {
                StudentFormDialog dlg = new StudentFormDialog((Frame) SwingUtilities.getWindowAncestor(this), target);
                dlg.setVisible(true);
                if (dlg.isSaved())
                    loadData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void onDelete() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante para eliminar.");
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        int opt = JOptionPane.showConfirmDialog(this, "¿Eliminar estudiante ID " + id + "?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (opt == JOptionPane.YES_OPTION) {
            try {
                controller.eliminarStudent(id);
                loadData();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error eliminando: " + e.getMessage());
            }
        }
    }
}
