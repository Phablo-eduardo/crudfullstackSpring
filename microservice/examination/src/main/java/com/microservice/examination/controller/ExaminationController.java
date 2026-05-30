package com.microservice.examination.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import com.microservice.examination.service.ExaminationService;
import com.microservice.examination.model.Examination;
import java.util.List;

@RestController
@RequestMapping(value = { "/api/examinations", "/api/examination" })
public class ExaminationController {
    private final ExaminationService service;

    public ExaminationController(ExaminationService examinationService) {
        this.service = examinationService;
    }

    @GetMapping
    public List<Examination> findAll() {
        return service.findAllExaminations();
    }

    @GetMapping("/example")
    public Examination example() {
        Examination sample = new Examination();
        sample.setDisciplineId(1L);
        sample.setName("Midterm Exam");
        sample.setType("WRITTEN");
        sample.setExamDate(java.time.LocalDateTime.now().plusWeeks(6));
        sample.setActive(true);
        return sample;
    }

    @PostMapping
    public Examination save(@RequestBody Examination examination) {
        return service.saveExamination(examination);
    }

    @PutMapping("/{id}")
    public Examination update(@PathVariable Long id, @RequestBody Examination examination) {
        return service.updateExamination(id, examination);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteByIdExamination(id);
    }
}
