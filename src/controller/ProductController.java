package controller;

import model.Product;
import service.ProductService;
import util.Validator;
import util.StringUtils;

/**
 * Product controller for handling product-related operations
 * Dependencies: Product, ProductService, Validator, StringUtils
 */
public class ProductController {
    
    private ProductService productService;
    
    public ProductController() {
        this.productService = ProductService.getInstance();
    }
    
    public String addProduct(String id, String name, double price, String category, int quantity) {
        try {
            if (Validator.isNullOrEmpty(id) || Validator.isNullOrEmpty(name)) {
                return "Error: ID and name are required fields";
            }
            
            Product product = productService.createProduct(id, name, price);
            product.setCategory(category);
            product.setQuantity(quantity);
            
            return "Success: Product " + StringUtils.capitalize(name) + " added successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String getProductInfo(String productId) {
        if (Validator.isNullOrEmpty(productId)) {
            return "Error: Product ID is required";
        }
        
        Product product = productService.getProductById(productId);
        if (Validator.isNull(product)) {
            return "Error: Product not found with ID: " + productId;
        }
        
        return product.displayDetailed();
    }
    
    public String listAllProducts() {
        var products = productService.getAllProducts();
        if (products.isEmpty()) {
            return "No products found";
        }
        
        StringBuilder result = new StringBuilder("All Products:\n");
        for (Product product : products) {
            result.append("- ").append(product.display()).append("\n");
        }
        return result.toString();
    }
    
    public String listProductsByCategory(String category) {
        if (Validator.isNullOrEmpty(category)) {
            return "Error: Category is required";
        }
        
        var products = productService.getProductsByCategory(category);
        if (products.isEmpty()) {
            return "No products found in category: " + StringUtils.capitalize(category);
        }
        
        StringBuilder result = new StringBuilder("Products in " + 
                                                 StringUtils.capitalize(category) + ":\n");
        for (Product product : products) {
            result.append("- ").append(product.display()).append("\n");
        }
        return result.toString();
    }
    
    public String updateStock(String productId, int quantity) {
        try {
            if (productService.updateStock(productId, quantity)) {
                Product product = productService.getProductById(productId);
                return "Success: Stock updated for " + product.getName() + 
                       ". New quantity: " + quantity;
            }
            return "Error: Failed to update stock";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String listInStockProducts() {
        var products = productService.getInStockProducts();
        if (products.isEmpty()) {
            return "No products in stock";
        }
        
        StringBuilder result = new StringBuilder("In-Stock Products:\n");
        for (Product product : products) {
            result.append("- ").append(product.display())
                  .append(" (Qty: ").append(product.getQuantity()).append(")\n");
        }
        return result.toString();
    }
    
    public String deleteProduct(String productId) {
        if (productService.deleteProduct(productId)) {
            return "Success: Product deleted successfully";
        }
        return "Error: Failed to delete product";
    }
    
    public String getProductStats() {
        int totalProducts = productService.getProductCount();
        int inStockProducts = productService.getInStockProducts().size();
        return String.format("Product Statistics - Total: %d, In Stock: %d, Out of Stock: %d", 
                           totalProducts, inStockProducts, totalProducts - inStockProducts);
    }
}
