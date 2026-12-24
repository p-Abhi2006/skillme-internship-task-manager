package com.taskmanager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        var loadedTasks = FileStorage.loadTasks();
        var loadedHabits = FileStorage.loadHabits();

        System.out.println("Loaded tasks: " + loadedTasks.size());
        System.out.println("Loaded habits: " + loadedHabits.size());

        TaskList taskList = new TaskList(loadedTasks);
        HabitTracker habitTracker = new HabitTracker(loadedHabits);
        System.out.println("Welcome to Task and Habit Tracker!");

        int choice;

        do {
            System.out.println("\n========== TASK & HABIT TRACKER ==========");
            System.out.println("1. Add task");
            System.out.println("2. List tasks");
            System.out.println("3. Complete task");
            System.out.println("4. Add habit");
            System.out.println("5. List habits");
            System.out.println("6. Mark habit done today");
            System.out.println("7. Filter tasks");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            choice = readInteger(sc);

            switch (choice) {

                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine().trim();

                    if (title.isEmpty()) {
                        System.out.println("Title cannot be empty.");
                        break;
                    }

                    Priority priority = readEnum(
                            sc, Priority.class, "Enter priority (LOW/MEDIUM/HIGH): "
                    );

                    if (priority == null) {
                        break;
                    }

                    Category category = readEnum(
                            sc, Category.class,
                            "Enter category (STUDY/WORK/PERSONAL/HEALTH/OTHER): "
                    );

                    if (category == null) {
                        break;
                    }

                    taskList.addTask(title, priority, category);
                    FileStorage.saveTasks(taskList.getTasks());
                    break;

                case 2:
                    taskList.listTasks();
                    break;

                case 3:
                    System.out.print("Enter task ID: ");
                    int taskId = readInteger(sc);

                    taskList.completeTask(taskId);
                    FileStorage.saveTasks(taskList.getTasks());
                    break;

                case 4:
                    System.out.print("Enter habit name: ");
                    String habitName = sc.nextLine().trim();

                    habitTracker.addHabit(habitName);
                    FileStorage.saveHabits(habitTracker.getHabits());
                    break;

                case 5:
                    habitTracker.listHabits();
                    break;

                case 6:
                    System.out.print("Enter habit ID: ");
                    int habitId = readInteger(sc);

                    habitTracker.markHabitDone(habitId);
                    FileStorage.saveHabits(habitTracker.getHabits());
                    break;

                case 7:
                    System.out.println("\n1. Filter by category");
                    System.out.println("2. Filter by priority");
                    System.out.print("Choose filter: ");

                    int filterChoice = readInteger(sc);

                    if (filterChoice == 1) {
                        Category filterCategory = readEnum(
                                sc, Category.class,
                                "Enter category: "
                        );

                        if (filterCategory != null) {
                            taskList.filterByCategory(filterCategory);
                        }

                    } else if (filterChoice == 2) {
                        Priority filterPriority = readEnum(
                                sc, Priority.class,
                                "Enter priority: "
                        );

                        if (filterPriority != null) {
                            taskList.filterByPriority(filterPriority);
                        }

                    } else {
                        System.out.println("Invalid filter choice.");
                    }
                    break;

                case 8:
                    FileStorage.saveTasks(taskList.getTasks());
                    FileStorage.saveHabits(habitTracker.getHabits());

                    System.out.println("Data saved successfully.");
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 8);

        sc.close();
    }

    private static int readInteger(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return -1;
        }
    }

    private static <T extends Enum<T>> T readEnum(
            Scanner sc, Class<T> enumClass, String prompt) {

        System.out.print(prompt);
        String input = sc.nextLine().trim().toUpperCase();

        try {
            return Enum.valueOf(enumClass, input);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid selection.");
            return null;
        }
    }
}