package custom_exceptions;

public class InvalidItemYear extends RuntimeException {
    public InvalidItemYear() {
        super("The item doesn't have an year.");
    }
}
