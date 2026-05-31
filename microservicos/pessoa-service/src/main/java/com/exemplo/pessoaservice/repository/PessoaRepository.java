package com.exemplo.pessoaservice.repository;

import com.exemplo.pessoaservice.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Reposit rio JPA do microservi o de Pessoas.
 * Herda todos os mtodos CRUD de JpaRepository.
 */
@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
    List<Pessoa> findByEmail(String email);

    List<Pessoa> findByIdade(int idade);

    List<Pessoa> findByNome(String nome);

    List<Pessoa> findByAtivo(boolean ativo);
}


