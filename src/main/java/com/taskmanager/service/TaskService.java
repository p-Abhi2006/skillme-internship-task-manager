package com.taskmanager.service;

import com.taskmanager.dto.CreateTaskRequest;
import com.taskmanager.entity.Category;
import com.taskmanager.entity.Task;
import com.taskmanager.exception.InvalidOperationException;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional
    public Task createTask(CreateTaskRequest request) {
        Task task = new Task(
                request.title().trim(),
                request.priority(),
                request.category()
        );
        return taskRepository.save(task);
    }

    @Transactional(readOnly = true)
    public List<Task> getTasks(Category category) {
        if (category != null) {
            return taskRepository.findByCategoryOrderByCompletedAscIdAsc(category);
        }
        return taskRepository.findAllByOrderByCompletedAscIdAsc();
    }

    @Transactional
    public Task completeTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with ID: " + id));

        if (task.isCompleted()) {
            throw new InvalidOperationException("Task already completed.");
        }

        task.markCompleted();
        return taskRepository.save(task);
    }
}
