package com.exemplo.matriculaservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exemplo.matriculaservice.model.Matricula;

/**
 * Reposit�rio JPA do microservi�o de Matr�culas.
 * Herda todos os m�todos CRUD de JpaRepository.
 */
@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    // Consulta customizada: buscar todas as matr�culas de uma pessoa
    List<Matricula> findByPessoaId(Long pessoaId);

    // Consulta customizada: buscar todas as matrculas por data de matrcula
    List<Matricula> findByDataMatricula(String dataMatricula);

    // Consulta customizada: buscar todas as matrculas de um curso
    List<Matricula> findByCursoId(Long cursoId);

    // Consulta customizada: buscar matrculas ativas
    List<Matricula> findByAtivo(boolean ativo);
}
