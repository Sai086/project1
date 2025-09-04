package com.example.service;

import com.example.entity.User;
import com.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    // Register a new user
    public User register(User u) {
        // Default role assignment
        if (u.getRole() == null || u.getRole().isEmpty()) {
            u.setRole("USER");  // keep it simple, no prefix
        }
        return repo.save(u);
    }

    // Fetch all users
    public List<User> getAll() {
        return repo.findAll();
    }

    // Find user by ID
    public Optional<User> findById(Long id) {
        return repo.findById(id);
    }

    // Delete a user
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // Find user by username
    public Optional<User> findByUsername(String username) {
        return repo.findByUsername(username);
    }
}
