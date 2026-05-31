package com.exemplo.cursoservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exemplo.cursoservice.model.Curso;

/**
 * Repositrio JPA do microservio de Cursos.
 * Herda todos os mtodos CRUD de JpaRepository.
 */
@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

    // Consulta customizada: buscar todas as pessoas
    List<Curso> findByPessoaId(Long pessoaId);

    // Consulta customizada: buscar todas as pessoas de um curso
    List<Curso> findByCursoId(Long cursoId);

    // Consulta customizada: buscar pessoas ativas
    List<Curso> findByAtivo(boolean ativo);
}
