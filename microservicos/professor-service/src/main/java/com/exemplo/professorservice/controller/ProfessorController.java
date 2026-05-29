package com.exemplo.professorservice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exemplo.professorservice.service.ProfessorService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.exemplo.professorservice.model.Professor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api/professor")
public class ProfessorController {

    @Autowired
    private ProfessorService service;

    @GetMapping("{id}")
    public Optional<Professor> listById(@PathVariable Long id) {
        return service.listByID(id);
    }

    @GetMapping("")
    public List<Professor> listProfessor() {
        return service.listProfessor();
    }

    @PostMapping("")
    public Professor addProfessor(@RequestBody Professor p) {
        return service.addProfessor(p);
    }

    @DeleteMapping("delete/{id}")
    public void deleteProfessor(@PathVariable Long id) {
        service.deleteProfessor(id);
    }

    @PutMapping("alter/{id}")
    public Professor putMethodName(@PathVariable Long id, @RequestBody Professor novoProfessor) {
        return service.altProfessor(id, novoProfessor);
    }

}
