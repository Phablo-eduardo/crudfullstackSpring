package com.microservice.gateway.controller;

import java.util.List;

import com.microservice.gateway.model.DisciplineReference;
import com.microservice.gateway.service.apiService.DisciplineService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/discipline")
public class DisciplineController {

    private final DisciplineService disciplineService;

    public DisciplineController(DisciplineService disciplineService) {
        this.disciplineService = disciplineService;
    }

    @GetMapping
    public List<DisciplineReference> findAll() {
        return disciplineService.listAllDisciplines();
    }

    @GetMapping("/{id}")
    public DisciplineReference findById(@PathVariable Long id) {
        return disciplineService.getDisciplineById(id);
    }

    @PostMapping
    public DisciplineReference save(@RequestBody DisciplineReference discipline) {
        return disciplineService.createDiscipline(discipline);
    }

    @PutMapping("/{id}")
    public DisciplineReference update(@PathVariable Long id, @RequestBody DisciplineReference discipline) {
        return disciplineService.updateDiscipline(id, discipline);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        disciplineService.deleteDiscipline(id);
    }
}
