/**
 * DoublyLinkedList - our own implementation of ListADT using
 * doubly linked nodes with head and tail references.
 * No java.util collection classes are used anywhere.
 *
 * @param <T> type of element stored in the list
 */
public class DoublyLinkedList<T> implements ListADT<T> {

    private DoublyLinkedNode<T> head;   // first node
    private DoublyLinkedNode<T> tail;   // last node
    private int count;                  // number of nodes

    public DoublyLinkedList() {
        head = null;
        tail = null;
        count = 0;
    }

    /** Adds to the tail in O(1) thanks to the tail reference. */
    @Override
    public void add(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Cannot add a null element.");
        }
        DoublyLinkedNode<T> newNode = new DoublyLinkedNode<>(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrevious(tail);
            tail = newNode;
        }
        count++;
    }

    /** Inserts at a 1-based position (1..size+1). */
    @Override
    public void add(int position, T element) throws InvalidPositionException {
        if (element == null) {
            throw new IllegalArgumentException("Cannot add a null element.");
        }
        if (position < 1 || position > count + 1) {
            throw new InvalidPositionException(position, count);
        }
        if (position == count + 1) {        // append at end
            add(element);
            return;
        }
        DoublyLinkedNode<T> newNode = new DoublyLinkedNode<>(element);
        if (position == 1) {                // new head
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
        } else {                            // somewhere in the middle
            DoublyLinkedNode<T> current = nodeAt(position);
            DoublyLinkedNode<T> before = current.getPrevious();
            before.setNext(newNode);
            newNode.setPrevious(before);
            newNode.setNext(current);
            current.setPrevious(newNode);
        }
        count++;
    }

    @Override
    public T remove(int position) throws InvalidPositionException, EmptyListException {
        if (isEmpty()) {
            throw new EmptyListException("Cannot remove: the list is empty.");
        }
        if (!isValidPosition(position)) {
            throw new InvalidPositionException(position, count);
        }
        DoublyLinkedNode<T> target = nodeAt(position);
        DoublyLinkedNode<T> before = target.getPrevious();
        DoublyLinkedNode<T> after = target.getNext();

        // Re-link the neighbours around the removed node
        if (before == null) {
            head = after;
        } else {
            before.setNext(after);
        }
        if (after == null) {
            tail = before;
        } else {
            after.setPrevious(before);
        }
        count--;
        return target.getData();
    }

    @Override
    public T get(int position) throws InvalidPositionException, EmptyListException {
        if (isEmpty()) {
            throw new EmptyListException("Cannot get: the list is empty.");
        }
        if (!isValidPosition(position)) {
            throw new InvalidPositionException(position, count);
        }
        return nodeAt(position).getData();
    }

    @Override
    public int size() { return count; }

    @Override
    public boolean isEmpty() { return count == 0; }

    /** Linear search from the head; uses equals() for comparison. */
    @Override
    public int indexOf(T target) {
        if (target == null || isEmpty()) {
            return -1;
        }
        DoublyLinkedNode<T> current = head;
        int position = 1;
        while (current != null) {
            if (current.getData().equals(target)) {
                return position;
            }
            current = current.getNext();
            position++;
        }
        return -1;
    }

    @Override
    public boolean contains(T target) { return indexOf(target) != -1; }

    @Override
    public boolean isValidPosition(int position) {
        return !isEmpty() && position >= 1 && position <= count;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        count = 0;
    }

    /**
     * Returns the node at a valid position. Walks from the head when the
     * position is in the first half and from the tail otherwise, so at most
     * size/2 nodes are visited - a benefit of the previous links.
     */
    private DoublyLinkedNode<T> nodeAt(int position) {
        DoublyLinkedNode<T> current;
        if (position <= count / 2) {
            current = head;
            for (int i = 1; i < position; i++) {
                current = current.getNext();
            }
        } else {
            current = tail;
            for (int i = count; i > position; i--) {
                current = current.getPrevious();
            }
        }
        return current;
    }

    /** Builds a text view of the list from head to tail. */
    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        DoublyLinkedNode<T> current = head;
        while (current != null) {
            text.append(current.getData());
            if (current.getNext() != null) {
                text.append(" <-> ");
            }
            current = current.getNext();
        }
        return text.append("]").toString();
    }

    /** Builds a text view from tail to head (proves the previous links work). */
    public String toReverseString() {
        StringBuilder text = new StringBuilder("[");
        DoublyLinkedNode<T> current = tail;
        while (current != null) {
            text.append(current.getData());
            if (current.getPrevious() != null) {
                text.append(" <-> ");
            }
            current = current.getPrevious();
        }
        return text.append("]").toString();
    }
}
