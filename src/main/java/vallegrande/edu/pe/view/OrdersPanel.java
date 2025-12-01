package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.OrderController;
import vallegrande.edu.pe.model.Order;
import vallegrande.edu.pe.model.OrderItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class OrdersPanel extends JPanel {
    private OrderController orderController;
    private JTable ordersTable;
    private DefaultTableModel tableModel;

    public OrdersPanel() {
        this.orderController = new OrderController();
        setLayout(new BorderLayout());
        initComponents();
        loadOrders();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Usuario", "Total", "Estado", "Método Pago", "Fecha", "Acciones"
        }, 0);
        ordersTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(ordersTable);
        add(scrollPane, BorderLayout.CENTER);

        // Botón para aprobar pago
        JButton approveButton = new JButton("Aprobar Pago");
        approveButton.addActionListener(e -> approveSelectedOrder());
        add(approveButton, BorderLayout.SOUTH);
    }

    private void loadOrders() {
        tableModel.setRowCount(0);
        List<Order> orders = orderController.getAllOrders();
        if (orders != null) {
            for (Order order : orders) {
                tableModel.addRow(new Object[]{
                        order.getId(),
                        order.getUserId(),
                        order.getTotalAmount(),
                        order.getStatus(),
                        order.getPaymentMethod(),
                        order.getCreatedAt(),
                        "Ver Detalles"
                });
            }
        }
    }

    private void approveSelectedOrder() {
        int selectedRow = ordersTable.getSelectedRow();
        if (selectedRow >= 0) {
            int orderId = (int) tableModel.getValueAt(selectedRow, 0);
            // Aquí podrías mostrar un diálogo para subir el comprobante de pago
            // orderController.approvePayment(orderId, paymentProofData, paymentProofType);
            JOptionPane.showMessageDialog(this, "Pago aprobado para el pedido ID: " + orderId);
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un pedido para aprobar el pago.");
        }
    }
}
