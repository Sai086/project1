package com.example.controller;

import com.example.entity.Task;
import com.example.entity.TaskAssignment;
import com.example.entity.User;
import com.example.repository.TaskRepository;
import com.example.repository.UserRepository;
import com.example.repository.TaskAssignmentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private final TaskRepository taskRepo;
    private final UserRepository userRepo;
    private final TaskAssignmentRepository assignmentRepo;

    public TaskController(TaskRepository taskRepo,
                          UserRepository userRepo,
                          TaskAssignmentRepository assignmentRepo) {
        this.taskRepo = taskRepo;
        this.userRepo = userRepo;
        this.assignmentRepo = assignmentRepo;
    }

    // Admin view of tasks
    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskRepo.findAll());
        model.addAttribute("users", userRepo.findAll());
        return "admin/tasks"; // admin/tasks.html
    }

    // Create + assign task
    @PostMapping
    public String saveTask(@RequestParam String title,
                           @RequestParam String description,
                           @RequestParam(required = false) List<Long> userIds) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(Task.Status.PENDING);

        // Save the task first
        Task savedTask = taskRepo.save(task);

        // Assign users if any selected
        if (userIds != null) {
            List<User> users = userRepo.findAllById(userIds);
            for (User user : users) {
                TaskAssignment assignment = new TaskAssignment();
                assignment.setTask(savedTask);
                assignment.setUser(user);
                assignment.setAssignedBy("ADMIN"); // or get from session
                assignmentRepo.save(assignment);
            }
        }

        return "redirect:/tasks";
    }

    // Delete task
    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskRepo.deleteById(id);
        return "redirect:/tasks";
    }
}
