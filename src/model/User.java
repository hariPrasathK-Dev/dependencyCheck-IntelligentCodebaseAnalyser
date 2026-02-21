package model;

import util.Validator;

/**
 * User domain model
 * Dependencies: BaseEntity, Validator
 */
public class User extends BaseEntity {
    
    private String email;
    private String password;
    private int age;
    
    public User() {
        super();
    }
    
    public User(String id, String name, String email) {
        super(id, name);
        setEmail(email);
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        if (!Validator.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        if (Validator.isNullOrEmpty(password)) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        this.password = password;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        if (!Validator.isInRange(age, 0, 150)) {
            throw new IllegalArgumentException("Age must be between 0 and 150");
        }
        this.age = age;
    }
    
    @Override
    public String displayDetailed() {
        return super.displayDetailed() + String.format(", Email: %s, Age: %d", email, age);
    }
}
