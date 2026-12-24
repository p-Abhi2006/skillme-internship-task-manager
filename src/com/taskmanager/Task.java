package com.taskmanager;

public class Task {

    private final int id;
    private final String title;
    private final Priority priority;
    private final Category category;
    private boolean completed;

    public Task(int id, String title, Priority priority,
                Category category, boolean completed) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.category = category;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Priority getPriority() {
        return priority;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }
}