/**
 * Task - a single item on a student's study to-do list.
 * Two tasks are considered equal when their names match (ignoring case),
 * so the list can find or check a task just by its name.
 */
public class Task {

    private final String name;
    private final String module;
    private final String dueDate;

    public Task(String name, String module, String dueDate) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be empty.");
        }
        this.name = name.trim();
        this.module = module;
        this.dueDate = dueDate;
    }

    /** Convenience constructor used when only the name is known (e.g. searching). */
    public Task(String name) {
        this(name, "-", "-");
    }

    public String getName() { return name; }
    public String getModule() { return module; }
    public String getDueDate() { return dueDate; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Task)) return false;
        return name.equalsIgnoreCase(((Task) other).name);
    }

    @Override
    public int hashCode() { return name.toLowerCase().hashCode(); }

    @Override
    public String toString() { return name; }

    /** Longer description used when printing the list. */
    public String details() {
        return name + "  (module: " + module + ", due: " + dueDate + ")";
    }
}
