package custom_exceptions;

public class InvalidTemplatePath extends Exception {
    public InvalidTemplatePath(Exception ex) {
        super("The path for report is wrong.", ex);
    }
}
