package service;

import model.Order;
import model.User;
import model.Product;
import util.Validator;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/**
 * Order service for managing orders
 * Dependencies: Order, User, Product, UserService, ProductService, Validator
 */
public class OrderService {
    
    private Map<String, Order> orderDatabase;
    private UserService userService;
    private ProductService productService;
    private static OrderService instance;
    
    private OrderService() {
        this.orderDatabase = new HashMap<>();
        this.userService = UserService.getInstance();
        this.productService = ProductService.getInstance();
    }
    
    public static OrderService getInstance() {
        if (instance == null) {
            instance = new OrderService();
        }
        return instance;
    }
    
    public Order createOrder(String orderId, String orderName, String userId) {
        if (Validator.isNullOrEmpty(orderId)) {
            throw new IllegalArgumentException("Order ID cannot be null or empty");
        }
        
        if (orderDatabase.containsKey(orderId)) {
            throw new IllegalArgumentException("Order with ID " + orderId + " already exists");
        }
        
        User customer = userService.getUserById(userId);
        if (Validator.isNull(customer)) {
            throw new IllegalArgumentException("Customer not found with ID: " + userId);
        }
        
        Order order = new Order(orderId, orderName, customer);
        orderDatabase.put(orderId, order);
        return order;
    }
    
    public boolean addProductToOrder(String orderId, String productId) {
        Order order = orderDatabase.get(orderId);
        if (Validator.isNull(order)) {
            return false;
        }
        
        Product product = productService.getProductById(productId);
        if (Validator.isNull(product)) {
            return false;
        }
        
        if (!product.isInStock()) {
            return false;
        }
        
        order.addProduct(product);
        return true;
    }
    
    public Order getOrderById(String id) {
        if (Validator.isNullOrEmpty(id)) {
            return null;
        }
        return orderDatabase.get(id);
    }
    
    public List<Order> getAllOrders() {
        return new ArrayList<>(orderDatabase.values());
    }
    
    public List<Order> getOrdersByUser(String userId) {
        List<Order> result = new ArrayList<>();
        for (Order order : orderDatabase.values()) {
            if (order.getCustomer().getId().equals(userId)) {
                result.add(order);
            }
        }
        return result;
    }
    
    public List<Order> getOrdersByStatus(Order.OrderStatus status) {
        List<Order> result = new ArrayList<>();
        for (Order order : orderDatabase.values()) {
            if (order.getStatus() == status) {
                result.add(order);
            }
        }
        return result;
    }
    
    public boolean updateOrderStatus(String orderId, Order.OrderStatus status) {
        Order order = getOrderById(orderId);
        if (Validator.isNull(order)) {
            return false;
        }
        
        order.setStatus(status);
        return true;
    }
    
    public boolean cancelOrder(String orderId) {
        return updateOrderStatus(orderId, Order.OrderStatus.CANCELLED);
    }
    
    public int getOrderCount() {
        return orderDatabase.size();
    }
}
