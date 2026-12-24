package com.taskmanager;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Habit {

    private final String name;
    private int currentStreak;
    private LocalDate lastCompletedDate;
    private int longestStreak;

    public Habit(String name, int currentStreak,
                 LocalDate lastCompletedDate, int longestStreak) {
        this.name = name;
        this.currentStreak = currentStreak;
        this.lastCompletedDate = lastCompletedDate;
        this.longestStreak = longestStreak;
    }

    public String getName() {
        return name;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public LocalDate getLastCompletedDate() {
        return lastCompletedDate;
    }

    public int getLongestStreak() {
        return longestStreak;
    }


    public void markDoneToday() {
        markDoneOn(LocalDate.now());
    }

    public void markDoneOn(LocalDate date) {

        if (date == null) {
            System.out.println("Invalid completion date.");
            return;
        }

        if (lastCompletedDate == null) {
            currentStreak = 1;
        } else {
            long daysBetween = ChronoUnit.DAYS.between(
                    lastCompletedDate, date
            );

            if (daysBetween == 0) {
                System.out.println("Habit already completed today!");
                return;
            } else if (daysBetween == 1) {
                currentStreak++;
            } else if (daysBetween > 1) {
                currentStreak = 1;
            } else {
                System.out.println("Invalid future completion date.");
                return;
            }
        }

        lastCompletedDate = date;
        longestStreak = Math.max(longestStreak, currentStreak);

        System.out.println("Habit marked done! Current streak: "
                + currentStreak);
    }

}