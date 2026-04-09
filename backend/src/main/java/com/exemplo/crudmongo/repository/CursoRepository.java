package com.exemplo.crudmongo.repository;

import com.exemplo.crudmongo.Model.Curso;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//base para pesquisa e consultas
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

    // Buscar por nome contendo um texto (ex: parte do nome)
    List<Curso> findByNomeContainingIgnoreCase(String nome);

    // Paginação automática
    Page<Curso> findAll(Pageable pageable);
}
