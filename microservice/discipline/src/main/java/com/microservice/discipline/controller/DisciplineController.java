package com.microservice.discipline.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import com.microservice.discipline.service.DisciplineService;
import com.microservice.discipline.model.Discipline;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = { "/api/disciplines", "/api/discipline" })
public class DisciplineController {
    private final DisciplineService service;

    public DisciplineController(DisciplineService disciplineService) {
        this.service = disciplineService;
    }

    @GetMapping
    public List<Discipline> findAll() {
        return service.findAllDisciplines();
    }

    @GetMapping("/example")
    public Discipline example() {
        Discipline sample = new Discipline();
        sample.setName("Software Engineering");
        sample.setActive(true);
        return sample;
    }

    @PostMapping
    public Discipline save(@Valid @RequestBody Discipline discipline) {
        return service.saveDiscipline(discipline);
    }

    @PutMapping("/{id}")
    public Discipline update(@PathVariable Long id, @Valid @RequestBody Discipline discipline) {
        return service.updateDiscipline(id, discipline);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteByIdDiscipline(id);
    }
}
