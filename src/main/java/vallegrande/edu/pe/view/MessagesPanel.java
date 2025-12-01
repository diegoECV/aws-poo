package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.MessageController;
import vallegrande.edu.pe.model.Message;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MessagesPanel extends JPanel {
    private MessageController messageController;
    private JTable messagesTable;
    private DefaultTableModel tableModel;

    public MessagesPanel() {
        this.messageController = new MessageController();
        setLayout(new BorderLayout());
        initComponents();
        loadMessages();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Nombre", "Email", "Asunto", "Mensaje", "Fecha", "Leído", "Acciones"
        }, 0);
        messagesTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(messagesTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadMessages() {
        tableModel.setRowCount(0);
        List<Message> messages = messageController.getAllMessages();
        if (messages != null) {
            for (Message msg : messages) {
                tableModel.addRow(new Object[]{
                        msg.getId(),
                        msg.getName(),
                        msg.getEmail(),
                        msg.getSubject(),
                        msg.getMessage(),
                        msg.getCreatedAt(),
                        msg.isRead(),
                        "Ver Detalles"
                });
            }
        }
    }
}
