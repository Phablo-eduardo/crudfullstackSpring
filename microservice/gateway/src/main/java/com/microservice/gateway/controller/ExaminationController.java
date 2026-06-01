package com.microservice.gateway.controller;

import java.util.List;

import com.microservice.gateway.model.ExaminationReference;
import com.microservice.gateway.service.apiService.ExaminationService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/examination")
public class ExaminationController {

    private final ExaminationService examinationService;

    public ExaminationController(ExaminationService examinationService) {
        this.examinationService = examinationService;
    }

    @GetMapping
    public List<ExaminationReference> findAll() {
        return examinationService.listAllExaminations();
    }

    @GetMapping("/{id}")
    public ExaminationReference findById(@PathVariable Long id) {
        return examinationService.getExaminationById(id);
    }

    @PostMapping
    public ExaminationReference save(@RequestBody ExaminationReference examination) {
        return examinationService.createExamination(examination);
    }

    @PutMapping("/{id}")
    public ExaminationReference update(@PathVariable Long id, @RequestBody ExaminationReference examination) {
        return examinationService.updateExamination(id, examination);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        examinationService.deleteExamination(id);
    }
}
