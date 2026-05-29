package com.exemplo.pessoaservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.exemplo.pessoaservice.model.Pessoa;
import com.exemplo.pessoaservice.repository.PessoaRepository;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository repository;
    
    public List<Pessoa> listarTodasPessoas() {
        return repository.findAll();
    }

    public Pessoa salvarPessoa(Pessoa p) {
        return repository.save(p);
    }

    public Pessoa atualizarPessoa(@PathVariable Long id, Pessoa novapePessoa) {
        return repository.findById(id).map(p -> {
            p.setNome(novapePessoa.getNome());
            p.setEmail(novapePessoa.getEmail());
            p.setIdade(novapePessoa.getIdade());
            p.setAtivo(novapePessoa.isAtivo());
            return repository.save(p);
        }).orElseThrow(() -> new RuntimeException("Pessoa não encontrada."));
    }

    public void excluirPessoa(Long id) {
        repository.deleteById(id);
    }
    
}
