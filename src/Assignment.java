import java.time.LocalDate;

/**
 * One homework assignment or test that a student needs to keep track of.
 */
public class Assignment {
    // The course, name, due date, and priority never change once an assignment
    // is made, so they are final. The only thing that changes is whether it is done.
    private final String course;
    private final String name;
    // I used LocalDate instead of a String so dates sort in the right order.
    // As Strings, "10/01" would come before "9/30", which is wrong.
    // LocalDate also stops fake dates like February 31 from being saved.
    private final LocalDate dueDate;
    // Priority is always "High", "Medium", or "Low". The input is checked
    // before an Assignment is made, so no other value gets stored here.
    private final String priority;
    private boolean completed;

    public Assignment(String course, String name, LocalDate dueDate, String priority, boolean completed) {
        this.course = course;
        this.name = name;
        this.dueDate = dueDate;
        this.priority = priority;
        this.completed = completed;
    }

    public String getCourse() {
        return course;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    @Override
    public String toString() {
        String status;
        if (completed) {
            status = "[x]";
        } else {
            status = "[ ]";
        }
        return status + " " + course + " - " + name + " (due " + dueDate + ", " + priority + " priority)";
    }
}