package com.exemplo.crudmongo.repository;

import com.exemplo.crudmongo.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {




    // Buscar por nome contendo um texto (ex: parte do nome)
    java.util.List<Pessoa> findByNomeContainingIgnoreCase(String nome);

    // Buscar pessoas com idade exata
    List<Pessoa> findByIdade(Integer idade);

    // Paginação automática
    Page<Pessoa> findAll(Pageable pageable);
}
