package custom_exceptions;

public class InvalidPath extends Exception {
    public InvalidPath(Exception ex, String path) {
        super("The path '" + path + "' cannot be access.", ex);
    }
}