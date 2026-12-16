# In-Memory Task Manager

A simple, menu-driven task management application built using **Java 21** as part of my **SkillMe internship**. The application allows users to create, view, and complete tasks through a command-line interface.

## Features

- Create tasks with automatically generated unique IDs.
- Assign priorities: `HIGH`, `MEDIUM`, or `LOW`.
- Display all available tasks with their details and status.
- Mark pending tasks as completed using their task IDs.
- Prevent a task from being marked as completed more than once.
- Handle invalid or nonexistent task IDs.
- Display pending tasks before completed tasks.
- Validate user input to handle invalid entries.

## Technologies Used

- **Language:** Java 21
- **Concepts:** Object-Oriented Programming (OOP)
- **Collections:** Java Collections Framework, `List`, and `ArrayList`
- **Input Handling:** `Scanner`
- **Sorting:** `Comparator` and method references
- **Version Control:** Git

## Project Structure

```text
Skillme_internship/
├── README.md
├── .gitignore
└── src/
    └── com/
        └── taskmanager/
            ├── Main.java
            ├── Task.java
            └── TaskList.java
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 21 or later
- A terminal or command prompt

### 1. Clone the Repository

```bash
git clone https://github.com/p-Abhi2006/skillme-internship-task-manager.git
cd skillme-internship-task-manager
```

### 2. Compile the Application

```bash
javac -d out src/com/taskmanager/Task.java src/com/taskmanager/TaskList.java src/com/taskmanager/Main.java
```

### 3. Run the Application

```bash
java -cp out com.taskmanager.Main
```

## Application Menu

When the application starts, users are presented with the following menu:

```text
========== TASK MANAGER ==========
1. Add task
2. List tasks
3. Complete task
4. Exit
Enter your choice:
```

Select an option to perform the corresponding task management operation.

## Implementation Overview

| Class | Responsibility |
|---|---|
| `Task.java` | Represents a task and manages its properties, including ID, title, priority, and completion status. |
| `TaskList.java` | Manages task creation, storage, listing, sorting, and completion. |
| `Main.java` | Provides the interactive menu and handles user input and validation. |

## Data Storage

Tasks are stored in an in-memory `ArrayList`. This means task data is available only while the application is running. Tasks are not saved permanently and are reset when the application exits.

## Key Learning Outcomes

Through this project, I gained practical experience with:

- Creating classes, objects, and constructors in Java.
- Applying encapsulation through private fields and public methods.
- Working with the `List` interface and `ArrayList`.
- Iterating through collections using enhanced `for` loops.
- Sorting objects using `Comparator` and method references.
- Handling console input and validating user entries.
- Organizing Java code into packages and separate classes.
- Using Git for version control and maintaining a structured commit history.

---

**Project:** In-Memory Task Manager  
**Developed as part of:** SkillMe Java Internship