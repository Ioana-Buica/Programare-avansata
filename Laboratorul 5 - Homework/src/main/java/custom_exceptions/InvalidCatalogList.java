package custom_exceptions;

public class InvalidCatalogList extends RuntimeException {
    public InvalidCatalogList() {
        super("No item in list.");
    }
}