package com.microservice.examination.service;

import com.microservice.examination.model.Examination;
import com.microservice.examination.repository.ExaminationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class ExaminationService {
    private final ExaminationRepository repository;

    public ExaminationService(ExaminationRepository repository) {
        this.repository = repository;
    }

    public List<Examination> findAllExaminations() {
        return repository.findAll();
    }

    public Examination saveExamination(Examination examination) {
        return repository.save(examination);
    }

    public Examination updateExamination(@PathVariable Long id, @RequestBody Examination examination) {
        return repository.findById(id).map(existing -> {
            existing.setDisciplineId(examination.getDisciplineId());
            existing.setName(examination.getName());
            existing.setType(examination.getType());
            existing.setExamDate(examination.getExamDate());
            existing.setActive(examination.isActive());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Examination not found"));
    }

    public void deleteByIdExamination(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
