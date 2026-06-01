package com.exemplo.crudmongo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.exemplo.crudmongo.Model.Avaliacao;
import com.exemplo.crudmongo.repository.AvaliacaoRepository;

@Service
public class AvaliacaoService {

    private final AvaliacaoRepository repository;

    public AvaliacaoService(AvaliacaoRepository repository) {
        this.repository = repository;
    }

    public List<Avaliacao> listarTodas() {
        return repository.findAll();
    }

    public Avaliacao salvar(Avaliacao avaliacao) {
        return repository.save(avaliacao);
    }

    public Avaliacao atualizar(Long id, Avaliacao novaAvaliacao) {

        return repository.findById(id)
                .map(avaliacao -> {

                    avaliacao.setPessoaId(novaAvaliacao.getPessoaId());
                    avaliacao.setDisciplinaId(novaAvaliacao.getDisciplinaId());
                    avaliacao.setNota(novaAvaliacao.getNota());
                    avaliacao.setData(novaAvaliacao.getData());
                    avaliacao.setAtivo(novaAvaliacao.isAtivo());

                    return repository.save(avaliacao);

                })
                .orElseThrow(() ->
                        new RuntimeException("Avaliação não encontrada"));
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
