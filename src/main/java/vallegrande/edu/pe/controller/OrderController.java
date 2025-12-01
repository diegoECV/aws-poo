package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Order;
import vallegrande.edu.pe.model.OrderItem;
import vallegrande.edu.pe.service.OrderService;
import java.util.List;

public class OrderController {
    private OrderService orderService;

    public OrderController() {
        this.orderService = new OrderService();
    }

    public void createOrder(Order order) {
        orderService.createOrder(order);
    }

    public Order getOrderById(int id) {
        return orderService.getOrderById(id);
    }

    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    public void updateOrder(Order order) {
        orderService.updateOrder(order);
    }

    public void deleteOrder(int id) {
        orderService.deleteOrder(id);
    }

    public void approvePayment(int orderId, byte[] paymentProofData, String paymentProofType) {
        orderService.approvePayment(orderId, paymentProofData, paymentProofType);
    }

    public void updateOrderStatus(int orderId, String status) {
        orderService.updateOrderStatus(orderId, status);
    }

    public List<OrderItem> getOrderItems(int orderId) {
        return orderService.getOrderItems(orderId);
    }
}
