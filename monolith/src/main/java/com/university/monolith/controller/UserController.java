package com.university.monolith.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.university.monolith.service.UserService;
import com.university.monolith.model.Users;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(value = { "/api/users", "/api/user" })
public class UserController {
    private final UserService service;

    public UserController(UserService userService) {
        this.service = userService;
    }

    // CRUD endpoints for User entity
    @GetMapping
    public List<Users> findAll() {
        return service.findAllUsers();
    }

    @GetMapping("/example")
    public Users example() {
        Users sample = new Users();
        sample.setUsername("student1");
        sample.setEmail("student1@example.com");
        sample.setPassword("password123");
        sample.setName("Student One");
        sample.setAge(20);
        sample.setRole("STUDENT");
        sample.setActive(true);
        return sample;
    }

    @PostMapping
    public Users save(@RequestBody Users user) {
        return service.saveUser(user);
    }

    @PutMapping("/{id}")
    public Users update(@PathVariable Long id, @RequestBody Users user) {
        return service.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteByIdUser(id);
    }
}