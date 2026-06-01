package com.microservice.register.service;

import com.microservice.register.model.Register;
import com.microservice.register.repository.RegisterRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class RegisterService {
    private final RegisterRepository repository;

    public RegisterService(RegisterRepository repository) {
        this.repository = repository;
    }

    public List<Register> findAllRegisters() {
        return repository.findAll();
    }

    public Register saveRegister(Register register) {
        return repository.save(register);
    }

    public Register updateRegister(@PathVariable Long id, @RequestBody Register register) {
        return repository.findById(id).map(existing -> {
            existing.setUserId(register.getUserId());
            existing.setCourseId(register.getCourseId());
            existing.setInitDate(register.getInitDate());
            existing.setEndDate(register.getEndDate());
            existing.setActive(register.isActive());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Register not found"));
    }

    public void deleteByIdRegister(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
