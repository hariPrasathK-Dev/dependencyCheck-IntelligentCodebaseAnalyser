package util;

/**
 * Utility class for string operations
 * No dependencies - foundational class
 */
public class StringUtils {
    
    /**
     * Capitalizes the first letter of a string
     */
    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
    
    /**
     * Reverses a string
     */
    public static String reverse(String str) {
        if (str == null) {
            return null;
        }
        return new StringBuilder(str).reverse().toString();
    }
    
    /**
     * Truncates a string to a specified length
     */
    public static String truncate(String str, int length) {
        if (str == null || str.length() <= length) {
            return str;
        }
        return str.substring(0, length) + "...";
    }
    
    /**
     * Counts occurrences of a character in a string
     */
    public static int countOccurrences(String str, char ch) {
        if (str == null) {
            return 0;
        }
        int count = 0;
        for (char c : str.toCharArray()) {
            if (c == ch) {
                count++;
            }
        }
        return count;
    }
}
