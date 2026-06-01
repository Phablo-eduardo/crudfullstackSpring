package com.exemplo.pessoaservice.repository;

import com.exemplo.pessoaservice.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
    List<Pessoa> findByAtivo(boolean ativo);
    Optional<Pessoa> findByCpf(String cpf);
}