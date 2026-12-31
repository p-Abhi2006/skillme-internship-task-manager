package com.taskmanager.repository;

import com.taskmanager.entity.Habit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HabitRepository extends JpaRepository<Habit, Long> {

    boolean existsByNameIgnoreCase(String name);
}
