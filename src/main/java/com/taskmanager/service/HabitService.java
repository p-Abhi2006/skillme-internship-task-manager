package com.taskmanager.service;

import com.taskmanager.dto.CreateHabitRequest;
import com.taskmanager.entity.Habit;
import com.taskmanager.exception.DuplicateResourceException;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.repository.HabitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HabitService {

    private final HabitRepository habitRepository;

    public HabitService(HabitRepository habitRepository) {
        this.habitRepository = habitRepository;
    }

    @Transactional
    public Habit createHabit(CreateHabitRequest request) {
        String trimmedName = request.name().trim();

        if (habitRepository.existsByNameIgnoreCase(trimmedName)) {
            throw new DuplicateResourceException("Habit already exists: " + trimmedName);
        }

        Habit habit = new Habit(trimmedName);
        return habitRepository.save(habit);
    }

    @Transactional(readOnly = true)
    public List<Habit> getAllHabits() {
        return habitRepository.findAll();
    }

    @Transactional
    public Habit markHabitDoneToday(Long id) {
        Habit habit = habitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Habit not found with ID: " + id));

        habit.markDoneToday();
        return habitRepository.save(habit);
    }
}
