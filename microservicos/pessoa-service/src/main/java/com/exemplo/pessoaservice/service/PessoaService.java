package com.exemplo.pessoaservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.exemplo.pessoaservice.model.Pessoa;
import com.exemplo.pessoaservice.repository.PessoaRepository;

/**
 * Camada de negcio do microservio de Pessoas.
 * Toda a l�gica de neg�cio fica aqui ? o controller s� delega.
 */
@Service
public class PessoaService {

    private final PessoaRepository repository;

    public PessoaService(PessoaRepository repository) {
        this.repository = repository;
    }

    /** Lista todas as pessoas */
    public List<Pessoa> listarTodas() {
        return repository.findAll();
    }

    /** Busca uma pessoa pelo ID */
    public Optional<Pessoa> buscarPorId(Long id) {
        return repository.findById(id);
    }

    /** Lista pessoas por nome */
    public List<Pessoa> listarPorNome(String nome) {
        return repository.findByNome(nome);
    }

    /** Cria uma nova pessoa */
    public Pessoa salvar(Pessoa pessoa) {
        return repository.save(pessoa);
    }

    /** Busca uma pessoa pelo e-mail */
    public List<Pessoa> buscarPorEmail(String email) {
        return repository.findByEmail(email);
    }

    /** Atualiza uma pessoa existente */
    public Pessoa atualizar(Long id, Pessoa dados) {
        Pessoa existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa no encontrada: " + id));
        existente.setNome(dados.getNome());
        existente.setEmail(dados.getEmail());
        existente.setIdade(dados.getIdade());
        existente.setAtivo(dados.isAtivo());
        return repository.save(existente);
    }

    public void desativar(Long id) {
    Pessoa existente = repository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Pessoa não encontrada: " + id));
    existente.setAtivo(false);
    repository.save(existente);
}

    /** Remove permanentemente uma pessoa */
    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
