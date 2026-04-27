package com.exemplo.crudmongo.service;

import com.exemplo.crudmongo.Model.Professor;
import com.exemplo.crudmongo.repository.ProfessorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class ProfessorService {

    @Autowired
    private final ProfessorRepository repository;

    public ProfessorService(ProfessorRepository repository) {
        this.repository = repository;
    }

    public List<Professor> buscarporNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public List<Professor> buscarporIdade(Integer idade) {
        return repository.findByIdade(idade);
    }

    public Page<Professor> listarPaginado(int pagina, int tamanho) {
        return repository.findAll(PageRequest.of(pagina, tamanho));
    }

    public List<Professor> listarTodas() {
        return repository.findAll();
    }

    public Professor salvar(Professor professor) {
        return repository.save(professor);
    }

    public Professor atualizar(@PathVariable Long id, Professor novoProfessor) {
        return repository.findById(id).map(p -> {
            p.setNome(novoProfessor.getNome());
            p.setArea(novoProfessor.getArea());
            p.setAtivo(novoProfessor.isAtivo());
            return repository.save(p);
        }).orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}