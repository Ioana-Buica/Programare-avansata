package custom_exceptions;

public class InvalidTemplate extends Exception {
    public InvalidTemplate(Exception ex) {
        super("Invalid template.", ex);
    }
}