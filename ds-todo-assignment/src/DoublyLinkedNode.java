/**
 * DoublyLinkedNode - a single node of a doubly linked list.
 * Each node keeps a reference to the next AND the previous node,
 * which allows the list to be walked in both directions.
 *
 * @param <T> type of data held by the node
 */
public class DoublyLinkedNode<T> {

    private T data;
    private DoublyLinkedNode<T> next;
    private DoublyLinkedNode<T> previous;

    public DoublyLinkedNode(T data) {
        this.data = data;
        this.next = null;
        this.previous = null;
    }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }

    public DoublyLinkedNode<T> getNext() { return next; }
    public void setNext(DoublyLinkedNode<T> next) { this.next = next; }

    public DoublyLinkedNode<T> getPrevious() { return previous; }
    public void setPrevious(DoublyLinkedNode<T> previous) { this.previous = previous; }
}
