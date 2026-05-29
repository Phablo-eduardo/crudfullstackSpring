package com.exemplo.disciplinaservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.exemplo.disciplinaservice.model.Disciplina;
import com.exemplo.disciplinaservice.repository.DisciplinaRepository;

@Service
public class DisciplinaService {
    @Autowired
    private DisciplinaRepository repository;

    public List<Disciplina> listarDisciplina(){
        return repository.findAll();
    }

    public Disciplina salvarDisciplina(Disciplina d) {
        return repository.save(d);
    }

    public Disciplina alterarDisciplina(@PathVariable long id, Disciplina novaDisciplina) {
        return repository.findById(id).map(d -> {
            d.setNome(novaDisciplina.getNome());
            d.setAtivo(novaDisciplina.isAtivo());
            return repository.save(d);
        }).orElseThrow(() -> new RuntimeException("Disciplina não encontrada."));
    }

    public void excluirDisciplina(long id) {
        repository.deleteById(id);
    }
}
