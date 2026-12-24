# Task and Habit Tracker

A menu-driven **Java 21** console application developed as part of my **SkillMe Java Internship**.

The application allows users to manage daily tasks, organize them using categories and priorities, track habits with streak calculations, and persist data between application runs using text files.

## Features

### Task Management
- Create tasks with automatically generated unique IDs.
- Assign priorities: `LOW`, `MEDIUM`, or `HIGH`.
- Organize tasks into categories: `STUDY`, `WORK`, `PERSONAL`, `HEALTH`, or `OTHER`.
- Display tasks with their completion status.
- Mark pending tasks as completed.
- Prevent duplicate task completion.
- Display pending tasks before completed tasks.
- Filter tasks by category or priority.

### Habit Tracking
- Create and manage daily habits.
- Mark habits as completed for the current day.
- Track current and longest streaks.
- Increase streaks when completed on consecutive days.
- Reset the current streak after a missed day.
- Prevent multiple completions on the same day.

### File Persistence
- Save tasks and habits in separate text files.
- Load previously saved records when the application starts.
- Preserve task completion status and habit streak information.
- Handle missing files without crashing.
- Skip invalid or corrupted records during loading.

## Technologies Used

- **Language:** Java 21
- **Date and Time:** Java Time API (`LocalDate`, `ChronoUnit`)
- **Collections:** Java Collections Framework (`List`, `ArrayList`)
- **Enums:** `Priority` and `Category`
- **File Handling:** Java file I/O
- **Exception Handling:** `try-catch`
- **Input Handling:** `Scanner`
- **Sorting and Filtering:** `Comparator`
- **Version Control:** Git and GitHub

## Project Structure

```text
Skillme_internship/
├── data/
│   ├── tasks.txt
│   └── habits.txt
├── src/
│   └── com/
│       └── taskmanager/
│           ├── Main.java
│           ├── Task.java
│           ├── TaskList.java
│           ├── Priority.java
│           ├── Category.java
│           ├── Habit.java
│           ├── HabitTracker.java
│           └── FileStorage.java
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 21 or later
- Terminal or command prompt

### 1. Clone the Repository

```bash
git clone https://github.com/p-Abhi2006/skillme-internship-task-manager.git
cd skillme-internship-task-manager
```

### 2. Compile the Application

```bash
javac -d out src/com/taskmanager/*.java
```

### 3. Run the Application

```bash
java -cp out com.taskmanager.Main
```

## Application Menu

```text
========== TASK & HABIT TRACKER ==========
1. Add task
2. List tasks
3. Complete task
4. Add habit
5. List habits
6. Mark habit done today
7. Filter tasks
8. Exit
```

Select a menu option to perform the corresponding operation.

## Habit Streak Logic

The application uses `LocalDate` and `ChronoUnit.DAYS.between()` to calculate the number of days between habit completions.

| Scenario | Behaviour |
|---|---|
| First completion | Current streak becomes 1 |
| Consecutive-day completion | Current streak increases by 1 |
| Same-day completion | No change to the streak |
| Missed day | Current streak resets to 1 |
| New longest streak | Longest streak is updated |

The `longestStreak` field preserves the user's best streak even when the current streak resets.

## Data Storage

The application stores data in:

- `data/tasks.txt` – task details, priority, category, and completion status.
- `data/habits.txt` – habit names, current streaks, last completion dates, and longest streaks.

Task titles and habit names are Base64-encoded before being written to the files. Enum values are stored using their names.

Data is loaded during startup and saved when the application exits and when changes are made.

## Implementation Overview

| Class | Responsibility |
|---|---|
| `Main.java` | Application entry point and menu interaction |
| `Task.java` | Represents an individual task |
| `TaskList.java` | Manages task creation, listing, completion, and filtering |
| `Priority.java` | Defines available task priorities |
| `Category.java` | Defines available task categories |
| `Habit.java` | Represents a habit and manages streak calculations |
| `HabitTracker.java` | Manages habit creation, listing, and completion |
| `FileStorage.java` | Handles saving and loading tasks and habits |

## Key Learning Outcomes

Through this project, I gained practical experience with:

- Object-oriented programming and encapsulation.
- Composition between Java classes.
- Enums for representing fixed values.
- Java Collections Framework and `ArrayList`.
- Date calculations using `LocalDate` and `ChronoUnit`.
- File reading, writing, and data persistence.
- Exception handling and validation of corrupted records.
- Separating application logic into multiple classes.
- Testing different habit streak scenarios.
- Using Git and GitHub for version control.

---

**Project:** Task and Habit Tracker  
**Developed as part of:** SkillMe Java Internship  
**Language:** Java 21
