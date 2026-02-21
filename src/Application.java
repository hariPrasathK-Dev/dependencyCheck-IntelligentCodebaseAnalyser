import controller.UserController;
import controller.ProductController;
import controller.OrderController;

/**
 * Main Application class
 * Dependencies: UserController, ProductController, OrderController
 * This class demonstrates the complete dependency chain:
 * Main -> Controllers -> Services -> Models -> Utils/Interfaces
 */
public class Application {
    
    private UserController userController;
    private ProductController productController;
    private OrderController orderController;
    
    public Application() {
        this.userController = new UserController();
        this.productController = new ProductController();
        this.orderController = new OrderController();
    }
    
    public void run() {
        System.out.println("=== E-Commerce Application Started ===\n");
        
        // Demo: Create users
        System.out.println("--- Creating Users ---");
        System.out.println(userController.registerUser("U001", "john doe", 
                          "john@example.com", "password123", 25));
        System.out.println(userController.registerUser("U002", "jane smith", 
                          "jane@example.com", "password456", 30));
        System.out.println(userController.registerUser("U003", "bob wilson", 
                          "bob@example.com", "password789", 28));
        System.out.println();
        
        // Demo: Create products
        System.out.println("--- Adding Products ---");
        System.out.println(productController.addProduct("P001", "laptop", 999.99, 
                          "electronics", 10));
        System.out.println(productController.addProduct("P002", "smartphone", 599.99, 
                          "electronics", 15));
        System.out.println(productController.addProduct("P003", "headphones", 79.99, 
                          "electronics", 25));
        System.out.println(productController.addProduct("P004", "desk chair", 199.99, 
                          "furniture", 8));
        System.out.println(productController.addProduct("P005", "coffee maker", 49.99, 
                          "appliances", 0)); // Out of stock
        System.out.println();
        
        // Demo: Display statistics
        System.out.println("--- Statistics ---");
        System.out.println(userController.getUserStats());
        System.out.println(productController.getProductStats());
        System.out.println();
        
        // Demo: List products by category
        System.out.println("--- Products by Category ---");
        System.out.println(productController.listProductsByCategory("electronics"));
        
        // Demo: Create orders
        System.out.println("--- Creating Orders ---");
        System.out.println(orderController.createOrder("O001", "Order for John", "U001"));
        System.out.println(orderController.addProductToOrder("O001", "P001"));
        System.out.println(orderController.addProductToOrder("O001", "P003"));
        System.out.println();
        
        System.out.println(orderController.createOrder("O002", "Order for Jane", "U002"));
        System.out.println(orderController.addProductToOrder("O002", "P002"));
        System.out.println(orderController.addProductToOrder("O002", "P004"));
        System.out.println();
        
        // Demo: Try to add out-of-stock product
        System.out.println("--- Testing Out of Stock ---");
        System.out.println(orderController.createOrder("O003", "Order for Bob", "U003"));
        System.out.println(orderController.addProductToOrder("O003", "P005")); // Should fail
        System.out.println();
        
        // Demo: Update order status
        System.out.println("--- Processing Orders ---");
        System.out.println(orderController.confirmOrder("O001"));
        System.out.println(orderController.shipOrder("O001"));
        System.out.println(orderController.deliverOrder("O001"));
        System.out.println();
        
        // Demo: Display order information
        System.out.println("--- Order Details ---");
        System.out.println(orderController.getOrderInfo("O001"));
        System.out.println(orderController.getOrderInfo("O002"));
        System.out.println();
        
        // Demo: List all users
        System.out.println("--- All Users ---");
        System.out.println(userController.listAllUsers());
        
        // Demo: Update user
        System.out.println("--- Updating User ---");
        System.out.println(userController.updateUserEmail("U001", "john.doe@newmail.com"));
        System.out.println(userController.getUserInfo("U001"));
        System.out.println();
        
        // Demo: Update stock
        System.out.println("--- Updating Stock ---");
        System.out.println(productController.updateStock("P005", 20));
        System.out.println(productController.getProductInfo("P005"));
        System.out.println();
        
        // Demo: In-stock products
        System.out.println("--- In-Stock Products ---");
        System.out.println(productController.listInStockProducts());
        
        // Demo: Final statistics
        System.out.println("--- Final Statistics ---");
        System.out.println(userController.getUserStats());
        System.out.println(productController.getProductStats());
        System.out.println(orderController.getOrderStats());
        
        System.out.println("\n=== Application Finished ===");
    }
    
    public static void main(String[] args) {
        Application app = new Application();
        app.run();
    }
}
