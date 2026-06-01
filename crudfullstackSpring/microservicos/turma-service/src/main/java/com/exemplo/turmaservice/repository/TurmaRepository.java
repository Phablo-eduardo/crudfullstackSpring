package com.exemplo.turmaservice.repository;

import com.exemplo.turmaservice.model.Turma;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
    List<Turma> findByAtivo(boolean ativo);
    List<Turma> findByDisciplinaId(Long disciplinaId);
    List<Turma> findByProfessorId(Long professorId);
    List<Turma> findBySemestre(String semestre);
}