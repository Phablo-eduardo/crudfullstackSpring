package com.university.monolith.service;

import com.university.monolith.model.Grade;
import com.university.monolith.repository.GradeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class GradeService {
    private final GradeRepository repository;

    public GradeService(GradeRepository repository) {
        this.repository = repository;
    }

    public List<Grade> findAllGrades() {
        return repository.findAll();
    }

    public Grade saveGrade(Grade grade) {
        return repository.save(grade);
    }

    public Grade updateGrade(@PathVariable Long id, @RequestBody Grade grade) {
        return repository.findById(id).map(existing -> {
            existing.setExaminationId(grade.getExaminationId());
            existing.setRegisterId(grade.getRegisterId());
            existing.setScore(grade.getScore());
            existing.setLetter(grade.getLetter());
            existing.setPassed(grade.isPassed());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Grade not found"));
    }

    public void deleteByIdGrade(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
