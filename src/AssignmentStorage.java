import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 * Saves assignments to a CSV file and loads them back, so they are still
 * there the next time the program runs.
 */
public class AssignmentStorage {
    private static final String FILE_NAME = "assignments.csv";

    public static ArrayList<Assignment> load() {
        ArrayList<Assignment> assignments = new ArrayList<>();
        File file = new File(FILE_NAME);

        // The first time someone runs the program there is no file yet.
        // That is normal, so I start with an empty list instead of showing an error.
        if (!file.exists()) {
            return assignments;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();
            while (line != null) {
                // Skip empty lines, like an extra blank line at the end of the file.
                if (!line.isBlank()) {
                    Assignment assignment = parseLine(line);
                    if (assignment == null) {
                        IO.println("Skipping a line in " + FILE_NAME + " that is not in the right format: " + line);
                    } else {
                        assignments.add(assignment);
                    }
                }
                line = reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            IO.println("Could not read " + FILE_NAME + ". Starting with an empty list.");
            return new ArrayList<>();
        }
        return assignments;
    }

    // Turns one line like "CS 193,Final project,2026-12-06,false,High" into an Assignment.
    // Returns null if the line is broken, so one bad line does not stop the
    // rest of the file from loading.
    private static Assignment parseLine(String line) {
        String[] parts = line.split(",");

        // Files saved before I added priority levels only have 4 parts.
        // I still load those lines and give them Medium priority, so an
        // older save file keeps working after this update.
        String priority;
        if (parts.length == 4) {
            priority = "Medium";
        } else if (parts.length == 5) {
            priority = parts[4];
        } else {
            return null;
        }

        if (!priority.equals("High") && !priority.equals("Medium") && !priority.equals("Low")) {
            return null;
        }

        try {
            LocalDate dueDate = LocalDate.parse(parts[2]);
            boolean completed = Boolean.parseBoolean(parts[3]);
            return new Assignment(parts[0], parts[1], dueDate, priority, completed);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    // I rewrite the whole file every time instead of only adding the newest line.
    // This is simpler, and it also saves changes to old lines, like marking
    // an assignment as completed.
    public static void save(ArrayList<Assignment> assignments) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));
            for (Assignment assignment : assignments) {
                // Priority goes at the end of the line, so older lines that do not
                // have it are just missing the last part (see parseLine).
                writer.println(assignment.getCourse() + "," + assignment.getName() + ","
                        + assignment.getDueDate() + "," + assignment.isCompleted() + ","
                        + assignment.getPriority());
            }
            // The text is not fully written to the file until the writer is closed,
            // so this line is needed or the save file could end up empty.
            writer.close();
        } catch (IOException e) {
            IO.println("Could not save to " + FILE_NAME + ". Your latest changes were not saved.");
        }
    }
}