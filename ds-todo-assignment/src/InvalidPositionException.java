/** Thrown when a position does not refer to an element of the list. */
public class InvalidPositionException extends Exception {
    public InvalidPositionException(int position, int size) {
        super("Invalid position " + position + ". Valid positions are "
              + (size == 0 ? "none (list is empty)" : "1 to " + size) + ".");
    }
}
