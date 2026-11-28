import java.time.LocalDate;
import java.util.ArrayList;

/**
 * A terminal app that helps students keep track of homework, tests, and due dates.
 */
public class AssignmentTracker {
    public static void main(String[] args) {
        // These assignments are typed in by hand for now. This lets me check that
        // the Assignment class works before I add user input in the next step.
        ArrayList<Assignment> assignments = new ArrayList<>();
        assignments.add(new Assignment("CS 193", "Final project", LocalDate.of(2026, 12, 6), false));
        assignments.add(new Assignment("MA 161", "Exam 2", LocalDate.of(2026, 12, 2), false));

        for (Assignment assignment : assignments) {
            System.out.println(assignment);
        }
    }
}