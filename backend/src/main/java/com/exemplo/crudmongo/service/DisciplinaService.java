package com.exemplo.crudmongo.service;

import com.exemplo.crudmongo.Model.Disciplina;
import com.exemplo.crudmongo.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class DisciplinaService {

    private final DisciplinaRepository repository;

    public DisciplinaService(DisciplinaRepository repository) {
        this.repository = repository;
    }

    public Disciplina salvar(Disciplina disciplina) {
        return repository.save(disciplina);
    }

    public List<Disciplina> listarTodas() {
        return repository.findAll();
    }

    public Disciplina atualizar(@PathVariable Long id, Disciplina novaDisciplina) {
        repository.findById(id).map(d -> {
            d.setNome(novaDisciplina.getNome());
            d.setCargaHoraria(novaDisciplina.getCargaHoraria());
            return repository.save(d);
        }).orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));
        return novaDisciplina;
    }
}
