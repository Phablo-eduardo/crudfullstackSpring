package com.microservice.discipline.service;

import com.microservice.discipline.model.Discipline;
import com.microservice.discipline.repository.DisciplineRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DisciplineService {
    private final DisciplineRepository repository;

    public DisciplineService(DisciplineRepository repository) {
        this.repository = repository;
    }

    public List<Discipline> findAllDisciplines() {
        return repository.findAll();
    }

    public Discipline saveDiscipline(Discipline discipline) {
        return repository.save(discipline);
    }

    public Discipline updateDiscipline(Long id, Discipline discipline) {
        return repository.findById(id).map(existing -> {
            existing.setName(discipline.getName());
            existing.setCourseId(discipline.getCourseId());
            existing.setAcademicHours(discipline.getAcademicHours());
            existing.setActive(discipline.isActive());
            existing.setCreatedAt(discipline.getCreatedAt());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Discipline not found"));
    }

    public void deleteByIdDiscipline(Long id) {
        repository.deleteById(id);
    }
}
