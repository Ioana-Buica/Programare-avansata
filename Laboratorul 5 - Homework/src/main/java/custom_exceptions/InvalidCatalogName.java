package custom_exceptions;

public class InvalidCatalogName extends RuntimeException {
    public InvalidCatalogName() {
        super("The catalog doesn't have a name.");
    }
}