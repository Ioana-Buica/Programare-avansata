package custom_exceptions;

public class InvalidItemTitle extends RuntimeException {
    public InvalidItemTitle() {
        super("The item doesn't have a title.");
    }
}
