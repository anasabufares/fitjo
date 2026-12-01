/** Thrown when an operation needs elements but the list is empty. */
public class EmptyListException extends Exception {
    public EmptyListException(String message) {
        super(message);
    }
}
