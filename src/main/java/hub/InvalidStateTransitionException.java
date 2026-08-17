package hub;

public class InvalidStateTransitionException extends Exception {
    public InvalidStateTransitionException(String message) {
        super(message);
    }
}
