package com.exemplo.cursoservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.exemplo.cursoservice.model.Curso;
import com.exemplo.cursoservice.repository.CursoRepository;


@Service
public class CursoService {
    @Autowired
    private CursoRepository repository;

    public List<Curso> listCursos() {
        return repository.findAll();
    }

    public Curso addCurso(Curso c) {
        return repository.save(c);
    }

    public Curso alterarCurso(@PathVariable Long id, Curso novoCurso) {
        return repository.findById(id).map(c -> {
            c.setNome(novoCurso.getNome());
            c.setCargaHoraria(novoCurso.getCargaHoraria());
            c.setAtivo(novoCurso.isAtivo());
            return repository.save(novoCurso);
        }).orElseThrow(() -> new RuntimeException("Curso não enontrado"));
    }

    public void deletCurso(Long id) {
        repository.deleteById(id);
    }
}
