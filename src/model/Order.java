package model;

import util.Validator;
import java.util.ArrayList;
import java.util.List;

/**
 * Order domain model
 * Dependencies: BaseEntity, User, Product, Validator
 * Demonstrates composition relationships
 */
public class Order extends BaseEntity {
    
    private User customer;
    private List<Product> products;
    private double totalAmount;
    private OrderStatus status;
    
    public enum OrderStatus {
        PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    }
    
    public Order() {
        super();
        this.products = new ArrayList<>();
        this.status = OrderStatus.PENDING;
    }
    
    public Order(String id, String name, User customer) {
        super(id, name);
        if (Validator.isNull(customer)) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        this.customer = customer;
        this.products = new ArrayList<>();
        this.status = OrderStatus.PENDING;
    }
    
    public User getCustomer() {
        return customer;
    }
    
    public void setCustomer(User customer) {
        if (Validator.isNull(customer)) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        this.customer = customer;
    }
    
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }
    
    public void addProduct(Product product) {
        if (!Validator.isNull(product)) {
            products.add(product);
            calculateTotal();
        }
    }
    
    public void removeProduct(Product product) {
        products.remove(product);
        calculateTotal();
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public OrderStatus getStatus() {
        return status;
    }
    
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    
    private void calculateTotal() {
        totalAmount = 0;
        for (Product product : products) {
            totalAmount += product.getPrice() * product.getQuantity();
        }
    }
    
    @Override
    public String displayDetailed() {
        return super.displayDetailed() + 
               String.format(", Customer: %s, Products: %d, Total: $%.2f, Status: %s", 
                           customer.getName(), products.size(), totalAmount, status);
    }
}
