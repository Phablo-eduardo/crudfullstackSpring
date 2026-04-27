package com.exemplo.crudmongo.repository;

import com.exemplo.crudmongo.Model.Professor;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    List<Professor> findByNomeContainingIgnoreCase(String nome);

    List<Professor> findByIdade(Integer idade);

    // Paginação automática
    Page<Professor> findAll(Pageable pageable);
}