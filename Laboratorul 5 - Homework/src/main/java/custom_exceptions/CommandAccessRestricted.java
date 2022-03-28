package custom_exceptions;

public class CommandAccessRestricted extends RuntimeException {
    public CommandAccessRestricted(String command) {
        super("You can't call the command '" + command + "' .");
    }
}
