package com.university.monolith.service;

import com.university.monolith.model.Discipline;
import com.university.monolith.repository.DisciplineRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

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

    public Discipline updateDiscipline(@PathVariable Long id, @RequestBody Discipline discipline) {
        return repository.findById(id).map(existing -> {
            existing.setName(discipline.getName());
            existing.setActive(discipline.isActive());
            existing.setCreatedAt(discipline.getCreatedAt());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Discipline not found"));
    }

    public void deleteByIdDiscipline(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
