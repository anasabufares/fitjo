import java.util.Scanner;

/**
 * ToDoListTest - contains the main method. Runs an automatic test of every
 * required ToDo functionality, then (optionally) an interactive menu.
 *
 * Run:  java ToDoListTest          -> automatic tests + interactive menu
 *       java ToDoListTest --auto   -> automatic tests only
 */
public class ToDoListTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        runAutomaticTests();
        boolean autoOnly = args.length > 0 && args[0].equals("--auto");
        if (!autoOnly) {
            runInteractiveMenu();
        }
    }

    /** Records and prints the result of one check. */
    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("  [PASS] " + description);
        } else {
            failed++;
            System.out.println("  [FAIL] " + description);
        }
    }

    private static void heading(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }

    private static void runAutomaticTests() {
        System.out.println("ToDo List (Doubly Linked List ADT) - automatic tests");
        ToDoList list = new ToDoList("Student");

        heading("TEST 1: Add todos");
        check("New list is empty", list.isEmpty());
        list.addTask(new Task("Read Chapter 4 Linked Lists", "Data Structures", "02/12"));
        list.addTask(new Task("Finish Java lab 6", "Programming", "03/12"));
        list.addTask(new Task("Revise for Maths quiz", "Discrete Maths", "04/12"));
        list.addTask(new Task("Write DS report draft", "Data Structures", "06/12"));
        list.addTask(new Task("Group meeting prep", "Software Eng", "07/12"));
        list.addTask(new Task("Submit DS project", "Data Structures", "09/12"));
        list.display();
        check("List is not empty after adding", !list.isEmpty());
        check("Duplicate task is rejected", !list.addTask(new Task("finish java lab 6")));
        System.out.println("  Forward : " + list.chainForward());
        System.out.println("  Backward: " + list.chainBackward());

        heading("TEST 2: Count todos");
        System.out.println("  Count = " + list.countTasks());
        check("Count is 6", list.countTasks() == 6);

        heading("TEST 3: Find a todo by its name");
        int pos = list.findTask("Write DS report draft");
        System.out.println("  \"Write DS report draft\" found at position " + pos);
        check("Found at position 4", pos == 4);
        int posCase = list.findTask("SUBMIT ds PROJECT");
        System.out.println("  \"SUBMIT ds PROJECT\" (any case) found at position " + posCase);
        check("Case-insensitive find returns 6", posCase == 6);
        int missing = list.findTask("Go to the gym");
        System.out.println("  \"Go to the gym\" -> " + missing);
        check("Missing task returns -1", missing == -1);

        heading("TEST 4: Check if a todo is on the list");
        boolean has1 = list.hasTask("Revise for Maths quiz");
        boolean has2 = list.hasTask("Buy groceries");
        System.out.println("  Is \"Revise for Maths quiz\" on the list? " + has1);
        System.out.println("  Is \"Buy groceries\" on the list? " + has2);
        check("Existing task -> true", has1);
        check("Absent task -> false", !has2);

        heading("TEST 5: Remove a todo by its position");
        Task removedMiddle = list.removeTask(3);
        check("Removed task 3 is 'Revise for Maths quiz'",
              removedMiddle != null && removedMiddle.getName().equals("Revise for Maths quiz"));
        Task removedFirst = list.removeTask(1);
        check("Removed head task", removedFirst != null);
        Task removedLast = list.removeTask(list.countTasks());
        check("Removed tail task", removedLast != null);
        list.display();
        check("Count is now 3", list.countTasks() == 3);
        check("Removed task no longer on list", !list.hasTask("Revise for Maths quiz"));
        System.out.println("  Forward : " + list.chainForward());
        System.out.println("  Backward: " + list.chainBackward());

        heading("TEST 6: Exception handling");
        check("Remove position 0 is rejected", list.removeTask(0) == null);
        check("Remove position 99 is rejected", list.removeTask(99) == null);
        check("Find with empty name returns -1", list.findTask("  ") == -1);
        ToDoList empty = new ToDoList("Empty");
        check("Remove from empty list is rejected", empty.removeTask(1) == null);
        check("Empty list count is 0", empty.countTasks() == 0);

        heading("SUMMARY");
        System.out.println("  Passed: " + passed + "   Failed: " + failed);
    }

    /** Simple menu so the user can try the ToDo list manually. */
    private static void runInteractiveMenu() {
        Scanner input = new Scanner(System.in);
        ToDoList list = new ToDoList("My");
        boolean running = true;

        heading("INTERACTIVE MODE");
        while (running) {
            System.out.println();
            System.out.println("1) Add  2) Count  3) Remove by position  4) Find by name"
                               + "  5) Check on list  6) Show  0) Exit");
            System.out.print("Choice: ");
            if (!input.hasNextLine()) {
                break;   // end of input
            }
            String choice = input.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Task name: ");
                    String name = input.nextLine();
                    System.out.print("Module: ");
                    String module = input.nextLine();
                    System.out.print("Due date: ");
                    String due = input.nextLine();
                    try {
                        list.addTask(new Task(name, module, due));
                    } catch (IllegalArgumentException e) {
                        System.out.println("  ! " + e.getMessage());
                    }
                    break;
                case "2":
                    System.out.println("  You have " + list.countTasks() + " task(s).");
                    break;
                case "3":
                    System.out.print("Position to remove: ");
                    try {
                        list.removeTask(Integer.parseInt(input.nextLine().trim()));
                    } catch (NumberFormatException e) {
                        System.out.println("  ! Please enter a whole number.");
                    }
                    break;
                case "4":
                    System.out.print("Name to find: ");
                    int p = list.findTask(input.nextLine());
                    System.out.println(p == -1 ? "  Not found." : "  Found at position " + p);
                    break;
                case "5":
                    System.out.print("Name to check: ");
                    System.out.println(list.hasTask(input.nextLine())
                                       ? "  Yes, it is on the list." : "  No, it is not on the list.");
                    break;
                case "6":
                    list.display();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("  ! Unknown option.");
            }
        }
        System.out.println("Goodbye!");
    }
}
