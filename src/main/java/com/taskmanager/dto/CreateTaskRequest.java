package com.taskmanager.dto;

import com.taskmanager.entity.Category;
import com.taskmanager.entity.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateTaskRequest(
        @NotBlank(message = "Task title cannot be empty.")
        String title,

        @NotNull(message = "Task priority is required.")
        Priority priority,

        @NotNull(message = "Task category is required.")
        Category category
) {
}
