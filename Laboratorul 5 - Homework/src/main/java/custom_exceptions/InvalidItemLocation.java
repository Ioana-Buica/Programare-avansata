package custom_exceptions;

public class InvalidItemLocation extends RuntimeException {
    public InvalidItemLocation() {
        super("The item doesn't have a location.");
    }
}