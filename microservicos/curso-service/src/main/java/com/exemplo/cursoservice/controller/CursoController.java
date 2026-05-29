package com.exemplo.cursoservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exemplo.cursoservice.model.Curso;
import com.exemplo.cursoservice.service.CursoService;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    @Autowired
    private CursoService service;

    @GetMapping
    public List<Curso> listCursos() {
        return service.listCursos();
    }

    @PostMapping("/add")
    public Curso addCurso(@RequestBody Curso c) {
        return service.addCurso(c);
    }

    @PutMapping("/alter/{id}")
    public Curso putMethodName(@PathVariable long id, @RequestBody Curso novoCurso) {
        return service.alterarCurso(id, novoCurso);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteCurso(@PathVariable long id) {
        service.deletCurso(id);
    }
}
