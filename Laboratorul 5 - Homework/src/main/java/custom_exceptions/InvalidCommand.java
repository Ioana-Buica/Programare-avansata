package custom_exceptions;

public class InvalidCommand extends RuntimeException {
    public InvalidCommand(String command) {
        super("The command '" + command + "' doesn't exist.");
    }
}