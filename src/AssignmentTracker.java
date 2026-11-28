import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 * A terminal app that helps students keep track of homework, tests, and due dates.
 */
public class AssignmentTracker {
    public static void main(String[] args) {
        ArrayList<Assignment> assignments = new ArrayList<>();
        boolean running = true;

        while (running) {
            printMenu();
            // I compare the choice as text instead of turning it into a number.
            // That way, if the user types a letter, they just see an error message
            // instead of the program crashing.
            String choice = IO.readln("Choose an option: ").trim();

            if (choice.equals("1")) {
                addAssignment(assignments);
            } else if (choice.equals("2")) {
                viewAllAssignments(assignments);
            } else if (choice.equals("0")) {
                running = false;
                IO.println("Goodbye!");
            } else {
                IO.println("That is not a menu option. Please try again.");
            }
        }
    }

    private static void printMenu() {
        IO.println();
        IO.println("=== Student Assignment Tracker ===");
        IO.println("1. Add an assignment");
        IO.println("2. View all assignments");
        // Exit is 0 so I can add new options later without changing the other numbers.
        IO.println("0. Exit");
    }

    private static void addAssignment(ArrayList<Assignment> assignments) {
        String course = IO.readln("Course (example: CS 193): ").trim();
        String name = IO.readln("Assignment name: ").trim();
        LocalDate dueDate = readDate();

        assignments.add(new Assignment(course, name, dueDate, false));
        IO.println("Added: " + name);
    }

    // Keeps asking until the user types a real date, so one typo does not crash the program.
    private static LocalDate readDate() {
        while (true) {
            String input = IO.readln("Due date (YYYY-MM-DD): ").trim();
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                IO.println("That is not a valid date. Use the format YYYY-MM-DD, like 2026-12-06.");
            }
        }
    }

    private static void viewAllAssignments(ArrayList<Assignment> assignments) {
        if (assignments.isEmpty()) {
            IO.println("You have no assignments yet.");
            return;
        }
        // The list starts at 1 instead of 0 because that is how people count.
        for (int i = 0; i < assignments.size(); i++) {
            IO.println((i + 1) + ". " + assignments.get(i));
        }
    }
}