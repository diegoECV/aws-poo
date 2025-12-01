package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.PensionController;
import vallegrande.edu.pe.model.Pension;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PensionsPanel extends JPanel {
    private PensionController pensionController;
    private JTable pensionsTable;
    private DefaultTableModel tableModel;

    public PensionsPanel() {
        this.pensionController = new PensionController();
        setLayout(new BorderLayout());
        initComponents();
        loadPensions();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Matrícula", "Mes", "Monto", "Vencimiento", "Estado", "Pago", "Acciones"
        }, 0);
        pensionsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(pensionsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadPensions() {
        tableModel.setRowCount(0);
        List<Pension> pensions = pensionController.getAllPensions();
        if (pensions != null) {
            for (Pension pension : pensions) {
                tableModel.addRow(new Object[]{
                        pension.getId(),
                        pension.getEnrollmentId(),
                        pension.getMonth(),
                        pension.getAmount(),
                        pension.getDueDate(),
                        pension.getStatus(),
                        pension.getPaymentDate(),
                        "Ver Detalles"
                });
            }
        }
    }
}
