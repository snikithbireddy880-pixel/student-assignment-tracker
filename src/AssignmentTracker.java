import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 * A terminal app that helps students keep track of homework, tests, and due dates.
 */
public class AssignmentTracker {
    public static void main(String[] args) {
        ArrayList<Assignment> assignments = AssignmentStorage.load();
        if (assignments.isEmpty()) {
            IO.println("No saved assignments yet. Starting with an empty list.");
        } else {
            IO.println("Loaded " + assignments.size() + " saved assignments.");
        }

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
            } else if (choice.equals("3")) {
                markAssignmentCompleted(assignments);
            } else if (choice.equals("4")) {
                viewUpcomingDeadlines(assignments);
            } else if (choice.equals("5")) {
                viewByPriority(assignments);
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
        IO.println("3. Mark an assignment as completed");
        IO.println("4. View upcoming deadlines");
        IO.println("5. View unfinished assignments by priority");
        // Exit is 0 so I can add new options later without changing the other numbers.
        IO.println("0. Exit");
    }

    private static void addAssignment(ArrayList<Assignment> assignments) {
        String course = readText("Course (example: CS 193): ");
        String name = readText("Assignment name: ");
        LocalDate dueDate = readDate();
        String priority = readPriority();

        assignments.add(new Assignment(course, name, dueDate, priority, false));
        // I save right after every change so nothing is lost if the
        // program is closed without choosing Exit.
        AssignmentStorage.save(assignments);
        IO.println("Added: " + name);
    }

    // Keeps asking until the user types something. Commas are not allowed because
    // the save file uses commas to separate the parts of each assignment, so a comma
    // in a name would break that line when the file is loaded again.
    private static String readText(String prompt) {
        while (true) {
            String input = IO.readln(prompt).trim();
            if (input.isEmpty()) {
                IO.println("This cannot be empty. Please type something.");
            } else if (input.contains(",")) {
                IO.println("Please do not use commas.");
            } else {
                return input;
            }
        }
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

    // Keeps asking until the user types high, medium, or low. Any mix of upper and
    // lower case works, but I always store it the same way ("High", "Medium", "Low")
    // so the same word is saved in the file every time.
    private static String readPriority() {
        while (true) {
            String input = IO.readln("Priority (high, medium, or low): ").trim().toLowerCase();
            if (input.equals("high")) {
                return "High";
            } else if (input.equals("medium")) {
                return "Medium";
            } else if (input.equals("low")) {
                return "Low";
            } else {
                IO.println("Please type high, medium, or low.");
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

    private static void markAssignmentCompleted(ArrayList<Assignment> assignments) {
        if (assignments.isEmpty()) {
            IO.println("You have no assignments to mark as completed.");
            return;
        }
        viewAllAssignments(assignments);
        String input = IO.readln("Enter the number of the assignment you finished: ").trim();

        // Unlike the menu, here I need a real number to find the assignment,
        // so I catch the error in case the user types something that is not a number.
        int number;
        try {
            number = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            IO.println("Please enter a number from the list.");
            return;
        }

        if (number < 1 || number > assignments.size()) {
            IO.println("There is no assignment with that number.");
            return;
        }

        // The list shows numbers starting at 1, but ArrayList positions start at 0,
        // so I subtract 1 to get the right assignment.
        Assignment assignment = assignments.get(number - 1);
        if (assignment.isCompleted()) {
            IO.println(assignment.getName() + " is already marked as completed.");
        } else {
            assignment.markCompleted();
            AssignmentStorage.save(assignments);
            IO.println("Marked as completed: " + assignment.getName());
        }
    }

    private static void viewUpcomingDeadlines(ArrayList<Assignment> assignments) {
        // I build a new list instead of changing the main one, so the numbers in
        // "View all assignments" stay the same.
        ArrayList<Assignment> upcoming = new ArrayList<>();

        for (Assignment assignment : assignments) {
            // Finished assignments are skipped because the student does not
            // need to worry about their deadlines anymore.
            if (!assignment.isCompleted()) {
                // Instead of sorting at the end, I put each assignment in the right
                // spot as I go. I move forward past every assignment that is due on
                // or before this one, then insert it there. This keeps the list in
                // order from soonest to latest the whole time.
                LocalDate dueDate = assignment.getDueDate();
                int position = 0;
                while (position < upcoming.size() && !upcoming.get(position).getDueDate().isAfter(dueDate)) {
                    position++;
                }
                upcoming.add(position, assignment);
            }
        }

        if (upcoming.isEmpty()) {
            IO.println("You have no unfinished assignments. Nice work!");
            return;
        }

        IO.println("Upcoming deadlines (soonest first):");
        for (Assignment assignment : upcoming) {
            IO.println("- " + assignment);
        }
    }

    private static void viewByPriority(ArrayList<Assignment> assignments) {
        // I go through the whole list once for each priority level, starting with
        // High. This prints the most important unfinished work first without
        // having to sort or change the main list.
        String[] levels = {"High", "Medium", "Low"};
        for (String level : levels) {
            IO.println(level + " priority:");
            boolean foundAny = false;
            for (Assignment assignment : assignments) {
                if (!assignment.isCompleted() && assignment.getPriority().equals(level)) {
                    IO.println("- " + assignment);
                    foundAny = true;
                }
            }
            if (!foundAny) {
                IO.println("- (nothing)");
            }
        }
    }
}