package com.example.service;

import com.example.entity.Task;
import com.example.entity.TaskAssignment;
import com.example.entity.User;
import com.example.repository.TaskAssignmentRepository;
import com.example.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final TaskAssignmentRepository taskAssignmentRepository;

    public TaskService(TaskRepository taskRepository, TaskAssignmentRepository taskAssignmentRepository) {
        this.taskRepository = taskRepository;
        this.taskAssignmentRepository = taskAssignmentRepository;
    }

    // Save or update task
    public Task save(Task task) {
        return taskRepository.save(task);
    }

    // Find all tasks
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    // Find task by ID
    public Optional<Task> findById(Long id) {
        return taskRepository.findById(id);
    }

    // Find tasks by status
    public List<Task> findByStatus(Task.Status status) {
        return taskRepository.findByStatus(status);
    }

    // Assign task to user
    public void assignTaskToUser(Task task, User user, String assignedBy) {
        TaskAssignment assignment = new TaskAssignment();
        assignment.setTask(task);
        assignment.setUser(user);
        assignment.setAssignedBy(assignedBy);
        taskAssignmentRepository.save(assignment);
    }
}
