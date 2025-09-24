package com.example.PlacementManagement.service;

import com.example.PlacementManagement.Entity.User;
import com.example.PlacementManagement.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    // Get all users
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // Get user by ID
    public Optional<User> getUserById(int id) {
        return userRepo.findById(id);
    }

    // Save or update user
    public User saveUser(User user) {
        return userRepo.save(user);
    }

    // Delete user by ID
    public void deleteUser(int id) {
        userRepo.deleteById(id);
    }
}