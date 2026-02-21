package controller;

import model.Order;
import service.OrderService;
import service.UserService;
import service.ProductService;
import util.Validator;

/**
 * Order controller for handling order-related operations
 * Dependencies: Order, OrderService, UserService, ProductService, Validator
 */
public class OrderController {
    
    private OrderService orderService;
    private UserService userService;
    private ProductService productService;
    
    public OrderController() {
        this.orderService = OrderService.getInstance();
        this.userService = UserService.getInstance();
        this.productService = ProductService.getInstance();
    }
    
    public String createOrder(String orderId, String orderName, String userId) {
        try {
            if (Validator.isNullOrEmpty(orderId)) {
                return "Error: Order ID is required";
            }
            
            Order order = orderService.createOrder(orderId, orderName, userId);
            return "Success: Order " + order.getName() + " created for " + 
                   order.getCustomer().getName();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String addProductToOrder(String orderId, String productId) {
        if (Validator.isNullOrEmpty(orderId) || Validator.isNullOrEmpty(productId)) {
            return "Error: Order ID and Product ID are required";
        }
        
        if (orderService.addProductToOrder(orderId, productId)) {
            return "Success: Product added to order";
        }
        return "Error: Failed to add product to order. Check if product is in stock.";
    }
    
    public String getOrderInfo(String orderId) {
        if (Validator.isNullOrEmpty(orderId)) {
            return "Error: Order ID is required";
        }
        
        Order order = orderService.getOrderById(orderId);
        if (Validator.isNull(order)) {
            return "Error: Order not found with ID: " + orderId;
        }
        
        return order.displayDetailed();
    }
    
    public String listAllOrders() {
        var orders = orderService.getAllOrders();
        if (orders.isEmpty()) {
            return "No orders found";
        }
        
        StringBuilder result = new StringBuilder("All Orders:\n");
        for (Order order : orders) {
            result.append("- ").append(order.display()).append("\n");
        }
        return result.toString();
    }
    
    public String listOrdersByUser(String userId) {
        if (Validator.isNullOrEmpty(userId)) {
            return "Error: User ID is required";
        }
        
        var orders = orderService.getOrdersByUser(userId);
        if (orders.isEmpty()) {
            return "No orders found for user: " + userId;
        }
        
        StringBuilder result = new StringBuilder("Orders for User " + userId + ":\n");
        for (Order order : orders) {
            result.append("- ").append(order.display()).append("\n");
        }
        return result.toString();
    }
    
    public String updateOrderStatus(String orderId, String status) {
        try {
            Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(status.toUpperCase());
            if (orderService.updateOrderStatus(orderId, orderStatus)) {
                return "Success: Order status updated to " + orderStatus;
            }
            return "Error: Failed to update order status";
        } catch (IllegalArgumentException e) {
            return "Error: Invalid status. Valid statuses: PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED";
        }
    }
    
    public String confirmOrder(String orderId) {
        return updateOrderStatus(orderId, "CONFIRMED");
    }
    
    public String shipOrder(String orderId) {
        return updateOrderStatus(orderId, "SHIPPED");
    }
    
    public String deliverOrder(String orderId) {
        return updateOrderStatus(orderId, "DELIVERED");
    }
    
    public String cancelOrder(String orderId) {
        if (orderService.cancelOrder(orderId)) {
            return "Success: Order cancelled successfully";
        }
        return "Error: Failed to cancel order";
    }
    
    public String getOrderStats() {
        int totalOrders = orderService.getOrderCount();
        int pendingOrders = orderService.getOrdersByStatus(Order.OrderStatus.PENDING).size();
        int confirmedOrders = orderService.getOrdersByStatus(Order.OrderStatus.CONFIRMED).size();
        int shippedOrders = orderService.getOrdersByStatus(Order.OrderStatus.SHIPPED).size();
        
        return String.format("Order Statistics - Total: %d, Pending: %d, Confirmed: %d, Shipped: %d", 
                           totalOrders, pendingOrders, confirmedOrders, shippedOrders);
    }
}
