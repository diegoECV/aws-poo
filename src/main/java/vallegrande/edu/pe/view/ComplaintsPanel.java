package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.ComplaintController;
import vallegrande.edu.pe.model.Complaint;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ComplaintsPanel extends JPanel {
    private ComplaintController complaintController;
    private JTable complaintsTable;
    private DefaultTableModel tableModel;

    public ComplaintsPanel() {
        this.complaintController = new ComplaintController();
        setLayout(new BorderLayout());
        initComponents();
        loadComplaints();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Nombre", "Apellido", "Tipo Doc", "N° Doc", "Teléfono", "Email", "Tipo Bien", "Monto", "Tipo Reclamo", "Estado", "Acciones"
        }, 0);
        complaintsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(complaintsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadComplaints() {
        tableModel.setRowCount(0);
        List<Complaint> complaints = complaintController.getAllComplaints();
        if (complaints != null) {
            for (Complaint cmp : complaints) {
                tableModel.addRow(new Object[]{
                        cmp.getId(),
                        cmp.getName(),
                        cmp.getLastname(),
                        cmp.getDocType(),
                        cmp.getDocumentNumber(),
                        cmp.getPhone(),
                        cmp.getEmail(),
                        cmp.getGoodType(),
                        cmp.getAmount(),
                        cmp.getClaimType(),
                        cmp.getStatus(),
                        "Ver Detalles"
                });
            }
        }
    }
}
