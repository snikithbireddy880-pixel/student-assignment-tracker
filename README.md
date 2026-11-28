# Student Assignment Tracker

A Java terminal app that helps college students keep track of homework, tests, and due dates.

## The Problem

College students have homework, projects, and tests from several classes at the same time, and it is easy to forget what is due and when. Each class posts its work in a different place, so there is no single list that shows everything. This project gives students one simple list where they can add their assignments, see what is due soonest, mark work as done, and have everything saved for next time.

## How It Works

The program runs in the terminal with a numbered menu. When it starts, it loads any saved assignments from `assignments.csv`. From the menu, you can:

- Add an assignment with a course, name, due date, and priority (high, medium, or low)
- View all assignments and whether they are done
- Mark an assignment as completed
- View unfinished assignments from the soonest due date to the latest
- View unfinished assignments grouped by priority

Every time you add an assignment or mark one as done, the whole list is saved back to `assignments.csv`, so nothing is lost when you close the program.

The code is split into three classes, and each one has one job:

- `src/Assignment.java` holds one assignment: its course, name, due date, priority, and whether it is done.
- `src/AssignmentStorage.java` loads assignments from the CSV file and saves them back.
- `src/AssignmentTracker.java` runs the menu, reads what the user types, and checks the input.

![System diagram](docs/student-assignment-tracker-system.png)

### Changes from my original plan

- My plan said to use Java's built-in sorting tools. I ended up writing my own loop that puts each assignment in the right spot by due date. It only uses things I already know (loops, `ArrayList`, and `LocalDate`), and I can explain every step of it.
- I added input checks that were not in the plan. Course and assignment names cannot be empty or contain commas, because a comma would break the line in the CSV file.
- I added priority levels from my Schedule list. The save file now has a fifth part for priority, and older save files without it still load. Those assignments get Medium priority.
- I updated the system diagram so it matches the final code.

## Tech Stack

- **Language:** Java 25 or newer. The program uses Java's built-in `IO` class to print and read input, and that class was added in Java 25.
- **Libraries:** Only Java's built-in libraries: `ArrayList`, `LocalDate`, and the file tools `BufferedReader`, `FileReader`, `PrintWriter`, and `FileWriter`.
- **Data storage:** A CSV file (`assignments.csv`) that the program creates by itself.
- **Version control:** Git and GitHub.
- **External APIs:** None.

## Setup and How to Run

1. Install the Java JDK, version 25 or newer, from [oracle.com](https://www.oracle.com/java/technologies/downloads/). Check that it worked. Both commands should print a version of 25 or higher:
   ```
   java -version
   javac -version
   ```
2. Clone the repository and go into the folder:
   ```
   git clone https://github.com/snikithbireddy880-pixel/student-assignment-tracker.git
   cd student-assignment-tracker
   ```
3. Compile the code:
   ```
   # Windows (PowerShell)
   javac -d out src\*.java

   # Mac or Linux
   javac -d out src/*.java
   ```
4. Run the program:
   ```
   java -cp out AssignmentTracker
   ```

The first time you run it, there is no save file yet, so the list starts empty. `assignments.csv` is created in the folder you ran the program from as soon as you add your first assignment. To start over with an empty list, delete `assignments.csv`.

Dates must be typed as `YYYY-MM-DD` with two digits for the month and day, like `2026-04-20` (not `2026-4-20`).

## Example

Adding an assignment. The first date is typed in the wrong format on purpose, so the program asks again instead of crashing:

```
No saved assignments yet. Starting with an empty list.

=== Student Assignment Tracker ===
1. Add an assignment
2. View all assignments
3. Mark an assignment as completed
4. View upcoming deadlines
5. View unfinished assignments by priority
0. Exit
Choose an option: 1
Course (example: CS 193): CS 180
Assignment name: Project 5
Due date (YYYY-MM-DD): 12/10/2026
That is not a valid date. Use the format YYYY-MM-DD, like 2026-12-06.
Due date (YYYY-MM-DD): 2026-12-10
Priority (high, medium, or low): high
Added: Project 5
```

After also adding `MA 161 - Exam 2` (due 2026-12-03, medium) and `ENGL 106 - Essay draft` (due 2026-12-01, low), option 4 lists them from the soonest due date to the latest, and option 5 groups them by priority:

```
Choose an option: 4
Upcoming deadlines (soonest first):
- [ ] ENGL 106 - Essay draft (due 2026-12-01, Low priority)
- [ ] MA 161 - Exam 2 (due 2026-12-03, Medium priority)
- [ ] CS 180 - Project 5 (due 2026-12-10, High priority)

Choose an option: 5
High priority:
- [ ] CS 180 - Project 5 (due 2026-12-10, High priority)
Medium priority:
- [ ] MA 161 - Exam 2 (due 2026-12-03, Medium priority)
Low priority:
- [ ] ENGL 106 - Essay draft (due 2026-12-01, Low priority)
```

Running the program again loads the saved list. Marking Exam 2 as completed removes it from the upcoming deadlines:

```
Loaded 3 saved assignments.

Choose an option: 3
1. [ ] CS 180 - Project 5 (due 2026-12-10, High priority)
2. [ ] MA 161 - Exam 2 (due 2026-12-03, Medium priority)
3. [ ] ENGL 106 - Essay draft (due 2026-12-01, Low priority)
Enter the number of the assignment you finished: 2
Marked as completed: Exam 2

Choose an option: 4
Upcoming deadlines (soonest first):
- [ ] ENGL 106 - Essay draft (due 2026-12-01, Low priority)
- [ ] CS 180 - Project 5 (due 2026-12-10, High priority)
```

This is what `assignments.csv` looks like after that. Each line is course, name, due date, completed, priority:

```
CS 180,Project 5,2026-12-10,false,High
MA 161,Exam 2,2026-12-03,true,Medium
ENGL 106,Essay draft,2026-12-01,false,Low
```

## Roadmap

- [x] Add assignments with a course, name, and due date
- [x] View all assignments
- [x] Mark assignments as completed
- [x] View upcoming assignments sorted by due date
- [x] Save and load assignments using a CSV file
- [x] Check user input so bad dates, empty text, and wrong menu choices do not crash the program
- [x] Priority levels (Schedule feature, built on the `feature/priority-levels` branch)
- [ ] Reminders for assignments that are due soon
- [ ] Weekly calendar view

## Demo

Video walkthrough: https://youtu.be/mi8jTJjsvik