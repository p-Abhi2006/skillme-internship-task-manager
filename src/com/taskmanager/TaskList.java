package com.taskmanager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskList {

    private final List<Task> tasks;
    private int nextId;

    public TaskList() {
        this.tasks = new ArrayList<>();
        this.nextId = 1;
    }

    public TaskList(List<Task> tasks) {
        this.tasks = new ArrayList<>(tasks);

        this.nextId = tasks.stream()
                .mapToInt(Task::getId)
                .max()
                .orElse(0) + 1;
    }

    public void addTask(String title, Priority priority,
                        Category category) {

        if (title == null || title.isBlank()) {
            System.out.println("Task title cannot be empty.");
            return;
        }

        Task task = new Task(
                nextId++, title.trim(), priority, category, false
        );

        tasks.add(task);
        System.out.println("Task added successfully!");
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        tasks.stream()
                .sorted(Comparator.comparing(Task::isCompleted))
                .forEach(this::displayTask);
    }

    private void displayTask(Task task) {
        System.out.println("-----------------------");
        System.out.println("ID: " + task.getId());
        System.out.println("Title: " + task.getTitle());
        System.out.println("Priority: " + task.getPriority());
        System.out.println("Category: " + task.getCategory());
        System.out.println("Status: "
                + (task.isCompleted() ? "Completed" : "Pending"));
    }

    public void completeTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                if (task.isCompleted()) {
                    System.out.println("Task already completed!");
                } else {
                    task.markCompleted();
                    System.out.println("Task completed successfully!");
                }
                return;
            }
        }

        System.out.println("Task ID not found.");
    }

    public void filterByCategory(Category category) {
        boolean found = false;

        for (Task task : tasks) {
            if (task.getCategory() == category) {
                displayTask(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No tasks found in this category.");
        }
    }

    public void filterByPriority(Priority priority) {
        boolean found = false;

        for (Task task : tasks) {
            if (task.getPriority() == priority) {
                displayTask(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No tasks found with this priority.");
        }
    }

    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }
}