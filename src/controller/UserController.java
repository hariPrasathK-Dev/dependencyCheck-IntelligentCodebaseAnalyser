package controller;

import model.User;
import service.UserService;
import util.Validator;
import util.StringUtils;

/**
 * User controller for handling user-related operations
 * Dependencies: User, UserService, Validator, StringUtils
 */
public class UserController {
    
    private UserService userService;
    
    public UserController() {
        this.userService = UserService.getInstance();
    }
    
    public String registerUser(String id, String name, String email, String password, int age) {
        try {
            if (Validator.isNullOrEmpty(id) || Validator.isNullOrEmpty(name)) {
                return "Error: ID and name are required fields";
            }
            
            User user = userService.createUser(id, name, email);
            user.setPassword(password);
            user.setAge(age);
            
            return "Success: User " + StringUtils.capitalize(name) + " registered successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String getUserInfo(String userId) {
        if (Validator.isNullOrEmpty(userId)) {
            return "Error: User ID is required";
        }
        
        User user = userService.getUserById(userId);
        if (Validator.isNull(user)) {
            return "Error: User not found with ID: " + userId;
        }
        
        return user.displayDetailed();
    }
    
    public String listAllUsers() {
        var users = userService.getAllUsers();
        if (users.isEmpty()) {
            return "No users found";
        }
        
        StringBuilder result = new StringBuilder("All Users:\n");
        for (User user : users) {
            result.append("- ").append(user.display()).append("\n");
        }
        return result.toString();
    }
    
    public String updateUserEmail(String userId, String newEmail) {
        try {
            User user = userService.getUserById(userId);
            if (Validator.isNull(user)) {
                return "Error: User not found with ID: " + userId;
            }
            
            user.setEmail(newEmail);
            userService.updateUser(user);
            return "Success: Email updated for user " + user.getName();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String deactivateUser(String userId) {
        User user = userService.getUserById(userId);
        if (Validator.isNull(user)) {
            return "Error: User not found with ID: " + userId;
        }
        
        user.setActive(false);
        userService.updateUser(user);
        return "Success: User " + user.getName() + " deactivated";
    }
    
    public String deleteUser(String userId) {
        if (userService.deleteUser(userId)) {
            return "Success: User deleted successfully";
        }
        return "Error: Failed to delete user";
    }
    
    public String getUserStats() {
        int totalUsers = userService.getUserCount();
        int activeUsers = userService.getActiveUsers().size();
        return String.format("User Statistics - Total: %d, Active: %d, Inactive: %d", 
                           totalUsers, activeUsers, totalUsers - activeUsers);
    }
}
