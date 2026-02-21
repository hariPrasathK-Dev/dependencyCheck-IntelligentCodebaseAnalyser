package service;

import model.Product;
import util.Validator;
import util.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/**
 * Product service for managing products
 * Dependencies: Product, Validator, StringUtils
 */
public class ProductService {
    
    private Map<String, Product> productDatabase;
    private static ProductService instance;
    
    private ProductService() {
        this.productDatabase = new HashMap<>();
    }
    
    public static ProductService getInstance() {
        if (instance == null) {
            instance = new ProductService();
        }
        return instance;
    }
    
    public Product createProduct(String id, String name, double price) {
        if (Validator.isNullOrEmpty(id)) {
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        }
        
        if (productDatabase.containsKey(id)) {
            throw new IllegalArgumentException("Product with ID " + id + " already exists");
        }
        
        Product product = new Product(id, name, price);
        productDatabase.put(id, product);
        return product;
    }
    
    public Product getProductById(String id) {
        if (Validator.isNullOrEmpty(id)) {
            return null;
        }
        return productDatabase.get(id);
    }
    
    public List<Product> getAllProducts() {
        return new ArrayList<>(productDatabase.values());
    }
    
    public List<Product> getProductsByCategory(String category) {
        List<Product> result = new ArrayList<>();
        String normalizedCategory = StringUtils.capitalize(category);
        
        for (Product product : productDatabase.values()) {
            if (product.getCategory() != null && 
                product.getCategory().equals(normalizedCategory)) {
                result.add(product);
            }
        }
        return result;
    }
    
    public List<Product> getInStockProducts() {
        List<Product> result = new ArrayList<>();
        for (Product product : productDatabase.values()) {
            if (product.isInStock()) {
                result.add(product);
            }
        }
        return result;
    }
    
    public boolean updateStock(String productId, int quantity) {
        Product product = getProductById(productId);
        if (Validator.isNull(product)) {
            return false;
        }
        
        product.setQuantity(quantity);
        return true;
    }
    
    public boolean deleteProduct(String id) {
        if (Validator.isNullOrEmpty(id)) {
            return false;
        }
        
        return productDatabase.remove(id) != null;
    }
    
    public int getProductCount() {
        return productDatabase.size();
    }
}
