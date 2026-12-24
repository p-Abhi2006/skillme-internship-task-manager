package com.taskmanager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.time.DateTimeException;
public class FileStorage {

    private static final Path DATA_DIRECTORY = Path.of("data");
    private static final Path TASK_FILE =
            DATA_DIRECTORY.resolve("tasks.txt");
    private static final Path HABIT_FILE =
            DATA_DIRECTORY.resolve("habits.txt");

    private static String encode(String value) {
        return Base64.getEncoder().encodeToString(
                value.getBytes(StandardCharsets.UTF_8)
        );
    }

    private static String decode(String value) {
        return new String(
                Base64.getDecoder().decode(value),
                StandardCharsets.UTF_8
        );
    }

    public static void saveTasks(List<Task> tasks) {
        try {
            Files.createDirectories(DATA_DIRECTORY);

            try (BufferedWriter writer = Files.newBufferedWriter(
                    TASK_FILE, StandardCharsets.UTF_8)) {

                for (Task task : tasks) {
                    String line = task.getId() + "|"
                            + encode(task.getTitle()) + "|"
                            + task.getPriority().name() + "|"
                            + task.getCategory().name() + "|"
                            + task.isCompleted();

                    writer.write(line);
                    writer.newLine();
                }
            }

        } catch (IOException e) {
            System.out.println("Unable to save tasks: "
                    + e.getMessage());
        }
    }

    public static List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();

        if (!Files.exists(TASK_FILE)) {
            return tasks;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                TASK_FILE, StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split("\\|", -1);

                    if (parts.length != 5) {
                        System.out.println("Skipping invalid task record: incorrect format.");
                        continue;
                    }
                    if (!parts[4].equalsIgnoreCase("true")
                            && !parts[4].equalsIgnoreCase("false")) {
                        throw new IllegalArgumentException("Invalid completion status");
                    }
                    Task task = new Task(
                            Integer.parseInt(parts[0]),
                            decode(parts[1]),
                            Priority.valueOf(parts[2]),
                            Category.valueOf(parts[3]),
                            Boolean.parseBoolean(parts[4])
                    );

                    tasks.add(task);

                } catch (IllegalArgumentException e) {
                    System.out.println(
                            "Skipping invalid task record."
                    );
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "Unable to load tasks. Starting with an empty list."
            );
        }

        return tasks;
    }

    public static void saveHabits(List<Habit> habits) {
        try {
            Files.createDirectories(DATA_DIRECTORY);

            try (BufferedWriter writer = Files.newBufferedWriter(
                    HABIT_FILE, StandardCharsets.UTF_8)) {

                for (Habit habit : habits) {
                    String lastDate =
                            habit.getLastCompletedDate() == null
                                    ? "NONE"
                                    : habit.getLastCompletedDate().toString();

                    String line = encode(habit.getName()) + "|"
                            + habit.getCurrentStreak() + "|"
                            + lastDate + "|"
                            + habit.getLongestStreak();

                    writer.write(line);
                    writer.newLine();
                }
            }

        } catch (IOException e) {
            System.out.println("Unable to save habits: "
                    + e.getMessage());
        }
    }

    public static List<Habit> loadHabits() {
        List<Habit> habits = new ArrayList<>();
        if (!Files.exists(HABIT_FILE)) {
            return habits;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                HABIT_FILE, StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split("\\|", -1);

                    if (parts.length != 4) {
                        System.out.println("Skipping invalid habit record: incorrect format.");
                        continue;
                    }

                    LocalDate lastDate = parts[2].equals("NONE")
                            ? null
                            : LocalDate.parse(parts[2]);

                    Habit habit = new Habit(
                            decode(parts[0]),
                            Integer.parseInt(parts[1]),
                            lastDate,
                            Integer.parseInt(parts[3])
                    );

                    habits.add(habit);

                } catch (IllegalArgumentException | DateTimeException e) {
                    System.out.println(
                            "Skipping invalid habit record."
                    );
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "Unable to load habits. Starting with an empty list."
            );
        }

        return habits;
    }
}