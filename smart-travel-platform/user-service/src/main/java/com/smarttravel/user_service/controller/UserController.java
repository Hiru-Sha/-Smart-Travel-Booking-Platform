package com.smarttravel.user_service.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.smarttravel.user_service.entity.User;
import com.smarttravel.user_service.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // Create new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return service.create(user);
    }

    // Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return service.getAll();
    }

    // Get user by ID
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return service.getById(id);
    }
}
