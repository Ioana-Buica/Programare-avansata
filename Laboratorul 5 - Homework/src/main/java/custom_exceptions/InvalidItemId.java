package custom_exceptions;

public class InvalidItemId extends RuntimeException {
    public InvalidItemId() {
        super("The item doesn't have an id.");
    }
}
