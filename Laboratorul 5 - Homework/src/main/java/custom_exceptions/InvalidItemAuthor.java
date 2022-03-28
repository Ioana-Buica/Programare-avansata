package custom_exceptions;

public class InvalidItemAuthor extends RuntimeException {
    public InvalidItemAuthor() {
        super("The item doesn't have an author.");
    }
}
