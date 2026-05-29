package com.exemplo.disciplinaservice.controller;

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

import com.exemplo.disciplinaservice.model.Disciplina;
import com.exemplo.disciplinaservice.service.DisciplinaService;

@RestController
@RequestMapping("/api/disciplina")
public class DisciplinaController {
    @Autowired
    private DisciplinaService service;

    @GetMapping
    public List<Disciplina> listarDisciplinaList() {
        return service.listarDisciplina();
    }

    @PostMapping("/add")
    public Disciplina postMethodName(@RequestBody Disciplina d) {
        return service.salvarDisciplina(d);
    }

    @PutMapping("/alter/{id}")
    public Disciplina putMethodName(@PathVariable long id, @RequestBody Disciplina d) {
        return service.alterarDisciplina(id, d);
    }

    @DeleteMapping("/delete/{id}")
    public void deletarDisiciplina(long id) {
        service.excluirDisciplina(id);
    }
}
