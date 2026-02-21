package util;

/**
 * Utility class for validation operations
 * No dependencies - foundational class
 */
public class Validator {
    
    /**
     * Validates if a string is null or empty
     */
    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    /**
     * Validates if an object is null
     */
    public static boolean isNull(Object obj) {
        return obj == null;
    }
    
    /**
     * Validates if a number is positive
     */
    public static boolean isPositive(int number) {
        return number > 0;
    }
    
    /**
     * Validates if a number is within a range
     */
    public static boolean isInRange(int number, int min, int max) {
        return number >= min && number <= max;
    }
    
    /**
     * Validates email format (basic validation)
     */
    public static boolean isValidEmail(String email) {
        if (isNullOrEmpty(email)) {
            return false;
        }
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
}
