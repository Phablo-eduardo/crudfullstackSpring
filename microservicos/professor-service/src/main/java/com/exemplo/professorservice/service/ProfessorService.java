package com.exemplo.professorservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.exemplo.professorservice.model.Professor;
import com.exemplo.professorservice.repository.ProfessorRepository;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository repository;

    public List<Professor> listProfessor() {
        return repository.findAll();
    }

    public Optional<Professor> listByID(Long id) {
        return repository.findById(id);
    }

    public Professor addProfessor(Professor p) {
        return repository.save(p);
    }

    public void deleteProfessor(Long id) {
        repository.deleteById(id);
    }

    public Professor altProfessor(Long id, Professor novaProfessor) {
        return repository.findById(id).map(p -> {
            p.setNome(novaProfessor.getNome());
            p.setIdade(novaProfessor.getIdade());
            p.setEmail(novaProfessor.getEmail());
            p.setArea(novaProfessor.getArea());
            p.setAtivo(novaProfessor.isAtivo());
            return repository.save(p);
        }).orElseThrow(() -> new RuntimeException("Professor não encontrado!"));
    }
}
