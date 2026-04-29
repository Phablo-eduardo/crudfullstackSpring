package com.exemplo.crudmongo.service;

import com.exemplo.crudmongo.Model.Disciplina;
import com.exemplo.crudmongo.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DisciplinaService {

    private final DisciplinaRepository repository;

    public DisciplinaService(DisciplinaRepository repository) {
        this.repository = repository;
    }

    // Salva nova disciplina
    public Disciplina salvar(Disciplina disciplina) {
        return repository.save(disciplina);
    }

    // Retorna todas as disciplinas
    public List<Disciplina> listarTodas() {
        return repository.findAll();
    }

    // Atualiza campos de uma disciplina existente
    public Disciplina atualizar(Long id, Disciplina novaDisciplina) {
        return repository.findById(id).map(d -> {
            d.setNome(novaDisciplina.getNome());
            d.setCargaHoraria(novaDisciplina.getCargaHoraria());
            return repository.save(d);
        }).orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));
    }

    // Deleta pelo ID — usa o deleteById herdado do JpaRepository
    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
