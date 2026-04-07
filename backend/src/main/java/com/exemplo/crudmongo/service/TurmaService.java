package com.exemplo.crudmongo.service;

import com.exemplo.crudmongo.Model.Turma;
import com.exemplo.crudmongo.repository.TurmaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    public List<Turma> listarTodas() {
        return turmaRepository.findAll();
    }

    public Turma salvar(Turma turma) {
        return turmaRepository.save(turma);
    }

    public Turma atualizar(@PathVariable Long id, Turma novaTurma) {
        return turmaRepository.findById(id).map(t -> {
            t.setNome(novaTurma.getNome());
            t.setArea(novaTurma.getArea());
            t.setAtivo(novaTurma.isAtivo());
            return turmaRepository.save(t);
        }).orElseThrow(()-> new RuntimeException("Turma não encontrada"));
    }

    public void delete(Long id) {
        turmaRepository.deleteById(id);
    }
}