package com.microservice.register.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.microservice.register.service.RegisterService;
import com.microservice.register.model.Register;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(value = { "/api/registers", "/api/register" })
public class RegisterController {
    private final RegisterService service;

    public RegisterController(RegisterService registerService) {
        this.service = registerService;
    }

    @GetMapping
    public List<Register> findAll() {
        return service.findAllRegisters();
    }

    @GetMapping("/example")
    public Register example() {
        Register sample = new Register();
        sample.setUserId(1L);
        sample.setCourseId(1L);
        sample.setInitDate(java.time.LocalDateTime.now());
        sample.setEndDate(java.time.LocalDateTime.now().plusMonths(4));
        sample.setActive(true);
        return sample;
    }

    @PostMapping
    public Register save(@RequestBody Register register) {
        return service.saveRegister(register);
    }

    @PutMapping("/{id}")
    public Register update(@PathVariable Long id, @RequestBody Register register) {
        return service.updateRegister(id, register);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteByIdRegister(id);
    }
}
