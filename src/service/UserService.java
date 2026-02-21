package service;

import model.User;
import util.Validator;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/**
 * User service for managing users
 * Dependencies: User, Validator
 */
public class UserService {
    
    private Map<String, User> userDatabase;
    private static UserService instance;
    
    private UserService() {
        this.userDatabase = new HashMap<>();
    }
    
    public static UserService getInstance() {
        if (instance == null) {
            instance = new UserService();
        }
        return instance;
    }
    
    public User createUser(String id, String name, String email) {
        if (Validator.isNullOrEmpty(id)) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        
        if (userDatabase.containsKey(id)) {
            throw new IllegalArgumentException("User with ID " + id + " already exists");
        }
        
        User user = new User(id, name, email);
        userDatabase.put(id, user);
        return user;
    }
    
    public User getUserById(String id) {
        if (Validator.isNullOrEmpty(id)) {
            return null;
        }
        return userDatabase.get(id);
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(userDatabase.values());
    }
    
    public boolean updateUser(User user) {
        if (Validator.isNull(user) || Validator.isNullOrEmpty(user.getId())) {
            return false;
        }
        
        if (!userDatabase.containsKey(user.getId())) {
            return false;
        }
        
        userDatabase.put(user.getId(), user);
        return true;
    }
    
    public boolean deleteUser(String id) {
        if (Validator.isNullOrEmpty(id)) {
            return false;
        }
        
        return userDatabase.remove(id) != null;
    }
    
    public List<User> getActiveUsers() {
        List<User> activeUsers = new ArrayList<>();
        for (User user : userDatabase.values()) {
            if (user.isActive()) {
                activeUsers.add(user);
            }
        }
        return activeUsers;
    }
    
    public int getUserCount() {
        return userDatabase.size();
    }
}
