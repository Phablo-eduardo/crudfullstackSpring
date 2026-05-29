package com.exemplo.cursoservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.cursoservice.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {

}