package com.exemplo.crudmongo.service;

import com.exemplo.crudmongo.Model.Avaliacao;
import com.exemplo.crudmongo.repository.AvaliacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class AvaliacaoService {

    private final AvaliacaoRepository repository;

    public AvaliacaoService(AvaliacaoRepository repository) {
        this.repository = repository;
    }

    public Avaliacao salvar(Avaliacao avaliacao) {
        return repository.save(avaliacao);
    }

    public List<Avaliacao> listarTodas() {
        return repository.findAll();
    }

    public Avaliacao atualizar(@PathVariable Long id, Avaliacao novaAvaliacao) {
        repository.findById(id).map(a -> {
            a.setNota(novaAvaliacao.getNota());
            a.setData(novaAvaliacao.getData());
            a.setAtivo(novaAvaliacao.isAtivo());
            return repository.save(a);
        }).orElseThrow(() -> new RuntimeException("Avaliação não encontrada"));
        return novaAvaliacao;
    }
}
