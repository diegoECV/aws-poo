package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.InternalMessageController;
import vallegrande.edu.pe.model.InternalMessage;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InternalMessagesPanel extends JPanel {
    private InternalMessageController internalMessageController;
    private JTable internalMessagesTable;
    private DefaultTableModel tableModel;

    public InternalMessagesPanel() {
        this.internalMessageController = new InternalMessageController();
        setLayout(new BorderLayout());
        initComponents();
        loadInternalMessages();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Remitente", "Destinatario", "Asunto", "Contenido", "Leído", "Fecha", "Acciones"
        }, 0);
        internalMessagesTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(internalMessagesTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadInternalMessages() {
        tableModel.setRowCount(0);
        List<InternalMessage> messages = internalMessageController.getAllInternalMessages();
        if (messages != null) {
            for (InternalMessage msg : messages) {
                tableModel.addRow(new Object[]{
                        msg.getId(),
                        msg.getSenderId(),
                        msg.getRecipientId(),
                        msg.getSubject(),
                        msg.getContent(),
                        msg.isRead(),
                        msg.getCreatedAt(),
                        "Ver Detalles"
                });
            }
        }
    }
}
