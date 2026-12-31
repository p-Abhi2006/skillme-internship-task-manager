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

## Week 3: Spring Boot REST API with H2

In Week 3, TaskForge was extended with a **Spring Boot 3.5.0** REST API (Java 21) backed by **Spring Data JPA** and an **H2** in-memory database, while preserving the original Week 1–2 console implementation under `src/com/taskmanager/`.

### Spring Boot Architecture

The REST API under `src/main/java/com/taskmanager/` follows a layered architecture:

- **Entity (`entity/`):** `Task`, `Habit`, `Priority`, and `Category` mapped to H2 tables via JPA (`@Entity`, `@Id`, `@GeneratedValue`, `@Enumerated(EnumType.STRING)`).
- **Repository (`repository/`):** `TaskRepository` and `HabitRepository` extending `JpaRepository` with derived query methods for ordering and category filtering.
- **Service (`service/`):** `TaskService` and `HabitService` encapsulating validation, duplicate-habit checks, task completion, and habit streak rules.
- **Controller (`controller/`):** `TaskController` and `HabitController` exposing REST endpoints with `ResponseEntity`.
- **DTOs & Exception Handling (`dto/`, `exception/`):** `CreateTaskRequest`, `CreateHabitRequest`, and `GlobalExceptionHandler` (`@RestControllerAdvice`) returning structured JSON errors (`400`, `404`, `409`).

### Maven Dependencies

Configured in `pom.xml` with **Java 21** and **Spring Boot 3.5.0**:

- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `com.h2database:h2`
- `spring-boot-starter-validation`
- `spring-boot-starter-test`

### H2 & JPA Configuration

Configured in `src/main/resources/application.properties`:

- **Server Port:** `8080`
- **Database URL:** `jdbc:h2:mem:taskforge`
- **Username:** `sa` (empty password)
- **Hibernate DDL:** `spring.jpa.hibernate.ddl-auto=update`
- **H2 Console:** Enabled at `http://localhost:8080/h2-console`

### Implemented Endpoints

#### Tasks (`/tasks`)
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/tasks` | Create a new task (returns `201 Created`) |
| `GET` | `/tasks` | Retrieve all tasks (pending before completed) |
| `GET` | `/tasks?category=STUDY` | Filter tasks by category (`STUDY`, `WORK`, `PERSONAL`, `HEALTH`, `OTHER`) |
| `PUT` | `/tasks/{id}/complete` | Mark a task completed (`404 Not Found` if ID does not exist) |

#### Habits (`/habits`)
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/habits` | Create a new unique habit (returns `201 Created`, `409 Conflict` on duplicate) |
| `GET` | `/habits` | Retrieve all habits |
| `PUT` | `/habits/{id}/mark-done` | Mark a habit done today and update streaks (`404 Not Found` if ID does not exist) |

### Running the Spring Boot Application

```bash
mvn spring-boot:run
```

Run tests:

```bash
mvn test
```

### Accessing the H2 Console

1. Start the application with `mvn spring-boot:run`.
2. Open `http://localhost:8080/h2-console` in your browser.
3. Set **JDBC URL** to `jdbc:h2:mem:taskforge`, **User Name** to `sa`, leave **Password** blank, and click **Connect**.

### Example API Requests

```bash
# Create a task
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Data JPA","priority":"HIGH","category":"STUDY"}'

# Get all tasks
curl http://localhost:8080/tasks

# Filter tasks by category
curl "http://localhost:8080/tasks?category=STUDY"

# Complete a task
curl -X PUT http://localhost:8080/tasks/1/complete

# Create a habit
curl -X POST http://localhost:8080/habits \
  -H "Content-Type: application/json" \
  -d '{"name":"Daily Coding"}'

# Get all habits
curl http://localhost:8080/habits

# Mark habit done today
curl -X PUT http://localhost:8080/habits/1/mark-done
```

---

**Project:** Task and Habit Tracker  
**Developed as part of:** SkillMe Java Internship  
**Language:** Java 21
