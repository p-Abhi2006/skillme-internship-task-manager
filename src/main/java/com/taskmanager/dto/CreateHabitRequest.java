package com.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateHabitRequest(
        @NotBlank(message = "Habit name cannot be empty.")
        String name
) {
}
