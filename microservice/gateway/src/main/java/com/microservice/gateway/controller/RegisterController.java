package com.microservice.gateway.controller;

import java.util.List;

import com.microservice.gateway.model.RegisterReference;
import com.microservice.gateway.service.apiService.RegisterService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/register")
public class RegisterController {

    private final RegisterService registerService;

    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }

    @GetMapping
    public List<RegisterReference> findAll() {
        return registerService.listAllRegisters();
    }

    @GetMapping("/{id}")
    public RegisterReference findById(@PathVariable Long id) {
        return registerService.getRegisterById(id);
    }

    @PostMapping
    public RegisterReference save(@RequestBody RegisterReference register) {
        return registerService.createRegister(register);
    }

    @PutMapping("/{id}")
    public RegisterReference update(@PathVariable Long id, @RequestBody RegisterReference register) {
        return registerService.updateRegister(id, register);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        registerService.deleteRegister(id);
    }
}
