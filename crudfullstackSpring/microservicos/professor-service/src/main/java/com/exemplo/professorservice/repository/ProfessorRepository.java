package com.exemplo.professorservice.repository;

import com.exemplo.professorservice.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
    List<Professor> findByAtivo(boolean ativo);
    List<Professor> findByDepartamentoId(Long departamentoId);
}