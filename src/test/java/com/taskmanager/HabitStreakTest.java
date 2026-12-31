package com.taskmanager;

import com.taskmanager.entity.Habit;
import com.taskmanager.exception.InvalidOperationException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HabitStreakTest {

    @Test
    void firstCompletionSetsStreakToOne() {
        Habit habit = new Habit("Read 20 pages");
        LocalDate day1 = LocalDate.of(2026, 12, 1);

        habit.markDoneOn(day1);

        assertEquals(1, habit.getCurrentStreak());
        assertEquals(1, habit.getLongestStreak());
        assertEquals(day1, habit.getLastCompletedDate());
    }

    @Test
    void consecutiveDayIncrementsStreakAndLongestStreak() {
        Habit habit = new Habit("Exercise");
        LocalDate day1 = LocalDate.of(2026, 12, 1);
        LocalDate day2 = LocalDate.of(2026, 12, 2);

        habit.markDoneOn(day1);
        habit.markDoneOn(day2);

        assertEquals(2, habit.getCurrentStreak());
        assertEquals(2, habit.getLongestStreak());
        assertEquals(day2, habit.getLastCompletedDate());
    }

    @Test
    void missedDayResetsCurrentStreakButPreservesLongestStreak() {
        Habit habit = new Habit("Meditate");
        habit.markDoneOn(LocalDate.of(2026, 12, 1));
        habit.markDoneOn(LocalDate.of(2026, 12, 2));
        habit.markDoneOn(LocalDate.of(2026, 12, 5));

        assertEquals(1, habit.getCurrentStreak());
        assertEquals(2, habit.getLongestStreak());
    }

    @Test
    void sameDayCompletionIsRejected() {
        Habit habit = new Habit("Journal");
        LocalDate day1 = LocalDate.of(2026, 12, 1);
        habit.markDoneOn(day1);

        assertThrows(InvalidOperationException.class, () -> habit.markDoneOn(day1));
        assertEquals(1, habit.getCurrentStreak());
    }

    @Test
    void futureDateIsRejected() {
        Habit habit = new Habit("Journal");
        habit.markDoneOn(LocalDate.of(2026, 12, 5));

        assertThrows(InvalidOperationException.class, () -> habit.markDoneOn(LocalDate.of(2026, 12, 4)));
    }

    @Test
    void nullDateIsRejected() {
        Habit habit = new Habit("Journal");

        assertThrows(InvalidOperationException.class, () -> habit.markDoneOn(null));
    }
}
