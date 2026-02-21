package interfaces;

/**
 * Interface for objects that have an identifier
 * No dependencies - foundational interface
 */
public interface Identifiable {
    
    /**
     * Gets the unique identifier
     */
    String getId();
    
    /**
     * Sets the unique identifier
     */
    void setId(String id);
}
