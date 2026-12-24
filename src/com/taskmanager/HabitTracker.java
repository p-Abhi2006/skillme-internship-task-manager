package com.taskmanager;

import java.util.ArrayList;
import java.util.List;

public class HabitTracker {

    private final List<Habit> habits;

    public HabitTracker() {
        habits = new ArrayList<>();
    }

    public HabitTracker(List<Habit> habits) {
        this.habits = new ArrayList<>(habits);
    }

    public void addHabit(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Habit name cannot be empty.");
            return;
        }

        for (Habit habit : habits) {
            if (habit.getName().equalsIgnoreCase(name.trim())) {
                System.out.println("Habit already exists.");
                return;
            }
        }

        habits.add(new Habit(name.trim(), 0, null, 0));
        System.out.println("Habit added successfully!");
    }

    public void listHabits() {
        if (habits.isEmpty()) {
            System.out.println("No habits available.");
            return;
        }

        for (int i = 0; i < habits.size(); i++) {
            Habit habit = habits.get(i);

            System.out.println("-----------------------");
            System.out.println("ID: " + (i + 1));
            System.out.println("Habit: " + habit.getName());
            System.out.println("Current streak: "
                    + habit.getCurrentStreak());
            System.out.println("Longest streak: "
                    + habit.getLongestStreak());
            System.out.println("Last completed: "
                    + (habit.getLastCompletedDate() == null
                    ? "Never" : habit.getLastCompletedDate()));
        }
    }

    public void markHabitDone(int id) {
        if (id < 1 || id > habits.size()) {
            System.out.println("Invalid habit ID.");
            return;
        }

        habits.get(id - 1).markDoneToday();
    }

    public List<Habit> getHabits() {
        return new ArrayList<>(habits);
    }
}