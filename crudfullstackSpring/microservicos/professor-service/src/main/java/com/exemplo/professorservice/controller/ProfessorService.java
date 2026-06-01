package com.exemplo.professorservice.controller;

import com.exemplo.professorservice.model.Professor;
import com.exemplo.professorservice.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {

    private final ProfessorRepository repository;

    public ProfessorService(ProfessorRepository repository) {
        this.repository = repository;
    }

    public List<Professor> listarTodos() {
        return repository.findAll();
    }

    public Optional<Professor> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Professor> listarAtivos() {
        return repository.findByAtivo(true);
    }

    public List<Professor> listarPorDepartamento(Long departamentoId) {
        return repository.findByDepartamentoId(departamentoId);
    }

    public Professor salvar(Professor professor) {
        return repository.save(professor);
    }

    public Professor atualizar(Long id, Professor dados) {
        Professor existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor nao encontrado: " + id));
        existente.setNome(dados.getNome());
        existente.setEmail(dados.getEmail());
        existente.setEspecialidade(dados.getEspecialidade());
        existente.setDepartamentoId(dados.getDepartamentoId());
        existente.setAtivo(dados.isAtivo());
        return repository.save(existente);
    }

    public void desativar(Long id) {
        Professor existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor nao encontrado: " + id));
        existente.setAtivo(false);
        repository.save(existente);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}