package interfaces;

/**
 * Interface for objects that can be displayed
 * No dependencies - foundational interface
 */
public interface Displayable {
    
    /**
     * Returns a display string representation
     */
    String display();
    
    /**
     * Returns a detailed display representation
     */
    String displayDetailed();
}
