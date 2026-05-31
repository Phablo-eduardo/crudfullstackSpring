package com.exemplo.disciplinaservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exemplo.disciplinaservice.model.Disciplina;

/**
 * Repositório JPA do microserviço de disciplinas.
 */
@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {

    List<Disciplina> findByNome(String nome);

    List<Disciplina> findByAtivo(boolean ativo);
}