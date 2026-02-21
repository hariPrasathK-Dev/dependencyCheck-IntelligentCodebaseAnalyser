package model;

import util.Validator;
import util.StringUtils;

/**
 * Product domain model
 * Dependencies: BaseEntity, Validator, StringUtils
 */
public class Product extends BaseEntity {
    
    private double price;
    private int quantity;
    private String category;
    private String description;
    
    public Product() {
        super();
    }
    
    public Product(String id, String name, double price) {
        super(id, name);
        setPrice(price);
        this.quantity = 0;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = StringUtils.capitalize(category);
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public boolean isInStock() {
        return Validator.isPositive(quantity);
    }
    
    @Override
    public String displayDetailed() {
        String desc = Validator.isNullOrEmpty(description) ? "No description" 
                      : StringUtils.truncate(description, 50);
        return super.displayDetailed() + 
               String.format(", Price: $%.2f, Quantity: %d, Category: %s, Description: %s", 
                           price, quantity, category, desc);
    }
}
