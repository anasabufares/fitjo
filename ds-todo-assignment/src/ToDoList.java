/**
 * ToDoList - the application class. It stores Task objects in our own
 * DoublyLinkedList ADT and offers the five operations required by the brief:
 * add, count, remove by position, find by name and check if on the list.
 */
public class ToDoList {

    private final ListADT<Task> tasks;
    private final String owner;

    public ToDoList(String owner) {
        this.owner = owner;
        this.tasks = new DoublyLinkedList<>();
    }

    /** 1. Add a todo (duplicates by name are rejected). */
    public boolean addTask(Task task) {
        if (task == null) {
            System.out.println("  ! Cannot add an empty task.");
            return false;
        }
        if (tasks.contains(task)) {
            System.out.println("  ! \"" + task.getName() + "\" is already on the list.");
            return false;
        }
        tasks.add(task);
        System.out.println("  + Added: " + task.details());
        return true;
    }

    /** 2. Count the todos in the list. */
    public int countTasks() {
        return tasks.size();
    }

    /** 3. Remove a todo by its (1-based) position. Returns null if it fails. */
    public Task removeTask(int position) {
        try {
            Task removed = tasks.remove(position);
            System.out.println("  - Removed #" + position + ": " + removed.getName());
            return removed;
        } catch (InvalidPositionException | EmptyListException e) {
            System.out.println("  ! Remove failed: " + e.getMessage());
            return null;
        }
    }

    /** 4. Find a todo by its name. Returns its position or -1. */
    public int findTask(String name) {
        try {
            return tasks.indexOf(new Task(name));
        } catch (IllegalArgumentException e) {
            System.out.println("  ! Find failed: " + e.getMessage());
            return -1;
        }
    }

    /** 5. Check if a todo is on the list. */
    public boolean hasTask(String name) {
        try {
            return tasks.contains(new Task(name));
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /** Returns the task at a position, or null when the position is invalid. */
    public Task getTask(int position) {
        try {
            return tasks.get(position);
        } catch (InvalidPositionException | EmptyListException e) {
            System.out.println("  ! Get failed: " + e.getMessage());
            return null;
        }
    }

    public boolean isEmpty() { return tasks.isEmpty(); }

    /** Prints the whole list with numbered positions. */
    public void display() {
        System.out.println("  " + owner + "'s ToDo list (" + countTasks() + " tasks):");
        if (isEmpty()) {
            System.out.println("    (no tasks)");
            return;
        }
        for (int i = 1; i <= countTasks(); i++) {
            System.out.println("    " + i + ". " + getTask(i).details());
        }
    }

    /** Exposes the forward / backward chain for the test output. */
    public String chainForward() { return tasks.toString(); }

    public String chainBackward() {
        return ((DoublyLinkedList<Task>) tasks).toReverseString();
    }
}
