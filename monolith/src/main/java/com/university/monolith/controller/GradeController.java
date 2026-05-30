package com.university.monolith.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import com.university.monolith.service.GradeService;
import com.university.monolith.model.Grade;
import java.util.List;

@RestController
@RequestMapping(value = { "/api/grades", "/api/grade" })
public class GradeController {
    private final GradeService service;

    public GradeController(GradeService gradeService) {
        this.service = gradeService;
    }

    @GetMapping
    public List<Grade> findAll() {
        return service.findAllGrades();
    }

    @GetMapping("/example")
    public Grade example() {
        Grade sample = new Grade();
        sample.setExaminationId(1L);
        sample.setRegisterId(1L);
        sample.setScore(88.5);
        sample.setLetter("B+");
        sample.setPassed(true);
        return sample;
    }

    @PostMapping
    public Grade save(@RequestBody Grade grade) {
        return service.saveGrade(grade);
    }

    @PutMapping("/{id}")
    public Grade update(@PathVariable Long id, @RequestBody Grade grade) {
        return service.updateGrade(id, grade);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteByIdGrade(id);
    }
}
