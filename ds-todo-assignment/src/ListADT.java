/**
 * ListADT - the abstract data type (contract) for a positional list.
 * Any list implementation used by the ToDo application must provide
 * these operations. Positions are 1-based to match how people number
 * items on a real to-do list.
 *
 * @param <T> type of element stored in the list
 */
public interface ListADT<T> {

    /** Adds an element to the end of the list. */
    void add(T element);

    /** Inserts an element at the given 1-based position. */
    void add(int position, T element) throws InvalidPositionException;

    /** Removes and returns the element at the given 1-based position. */
    T remove(int position) throws InvalidPositionException, EmptyListException;

    /** Returns the element at the given 1-based position without removing it. */
    T get(int position) throws InvalidPositionException, EmptyListException;

    /** Returns the number of elements in the list. */
    int size();

    /** Returns true when the list holds no elements. */
    boolean isEmpty();

    /** Returns the 1-based position of the first element equal to target, or -1. */
    int indexOf(T target);

    /** Returns true if the list contains an element equal to target. */
    boolean contains(T target);

    /** Checks that a position refers to an existing element (1..size). */
    boolean isValidPosition(int position);

    /** Removes every element from the list. */
    void clear();
}
