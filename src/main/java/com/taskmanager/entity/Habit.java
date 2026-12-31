package com.taskmanager.entity;

import com.taskmanager.exception.InvalidOperationException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "habits")
public class Habit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private int currentStreak;

    private LocalDate lastCompletedDate;

    @Column(nullable = false)
    private int longestStreak;

    public Habit() {
    }

    public Habit(String name) {
        this.name = name;
        this.currentStreak = 0;
        this.lastCompletedDate = null;
        this.longestStreak = 0;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
            throw new InvalidOperationException("Invalid completion date.");
        }

        if (lastCompletedDate == null) {
            currentStreak = 1;
        } else {
            long daysBetween = ChronoUnit.DAYS.between(lastCompletedDate, date);

            if (daysBetween == 0) {
                throw new InvalidOperationException("Habit already completed today.");
            } else if (daysBetween == 1) {
                currentStreak++;
            } else if (daysBetween > 1) {
                currentStreak = 1;
            } else {
                throw new InvalidOperationException("Invalid future completion date.");
            }
        }

        lastCompletedDate = date;
        longestStreak = Math.max(longestStreak, currentStreak);
    }
}
