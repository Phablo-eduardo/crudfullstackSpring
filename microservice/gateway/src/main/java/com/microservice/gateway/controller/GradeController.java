package com.microservice.gateway.controller;

import java.util.List;

import com.microservice.gateway.model.GradeReference;
import com.microservice.gateway.service.apiService.GradeService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/grade")
public class GradeController {

    private final GradeService gradeService;

    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    @GetMapping
    public List<GradeReference> findAll() {
        return gradeService.listAllGrades();
    }

    @GetMapping("/{id}")
    public GradeReference findById(@PathVariable Long id) {
        return gradeService.getGradeById(id);
    }

    @PostMapping
    public GradeReference save(@RequestBody GradeReference grade) {
        return gradeService.createGrade(grade);
    }

    @PutMapping("/{id}")
    public GradeReference update(@PathVariable Long id, @RequestBody GradeReference grade) {
        return gradeService.updateGrade(id, grade);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        gradeService.deleteGrade(id);
    }
}
