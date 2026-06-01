package com.exemplo.cursoservice.repository;

import com.exemplo.cursoservice.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByAtivo(boolean ativo);
    List<Curso> findByNomeContainingIgnoreCase(String nome);
}