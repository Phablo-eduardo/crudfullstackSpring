package com.exemplo.crudmongo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exemplo.crudmongo.Model.Turma;

@Repository
public interface TurmaRepository extends JpaRepository<Turma, Long> 
{   
}
