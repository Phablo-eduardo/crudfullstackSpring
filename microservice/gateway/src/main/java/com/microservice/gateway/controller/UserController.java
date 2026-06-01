package com.microservice.gateway.controller;

import java.util.List;

import com.microservice.gateway.model.UserReference;
import com.microservice.gateway.service.apiService.UserService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/users", "/api/user"})
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserReference> findAll() {
        return userService.listAllUsers();
    }

    @GetMapping("/{id}")
    public UserReference findById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public UserReference save(@RequestBody UserReference user) {
        return userService.createUser(user);
    }

    @PutMapping("/{id}")
    public UserReference update(@PathVariable Long id, @RequestBody UserReference user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}