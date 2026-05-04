package com.exemplo.crudmongo.service;

import com.exemplo.crudmongo.model.Pessoa;
import com.exemplo.crudmongo.repository.PessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {

    private final PessoaRepository repository;

    public PessoaService(PessoaRepository repository) {
        this.repository = repository;
    }

    // LISTAR
    public List<Pessoa> listarTodas() {
        return repository.findAll();
    }

    // 🔥 BUSCAR POR ID (ESSENCIAL PRO SEU TESTE)
    public Pessoa buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
    }

    // SALVAR
    public Pessoa salvar(Pessoa pessoa) {
        return repository.save(pessoa);
    }

    // ATUALIZAR
    public Pessoa atualizar(Long id, Pessoa pessoa) {
        Pessoa existente = buscarPorId(id);

        existente.setNome(pessoa.getNome());
        existente.setIdade(pessoa.getIdade());
        existente.setEmail(pessoa.getEmail());
        existente.setAtivo(pessoa.isAtivo());

        return repository.save(existente);
    }

    // DELETAR
    public void excluir(Long id) {
        repository.deleteById(id);
    }
}