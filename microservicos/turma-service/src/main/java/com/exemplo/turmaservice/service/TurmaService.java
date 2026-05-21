package com.exemplo.turmaservice.service;

import com.exemplo.turmaservice.model.Turma;
import com.exemplo.turmaservice.repository.TurmaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class TurmaService {

    private final TurmaRepository repository;
    private final RestTemplate restTemplate;

    public TurmaService(TurmaRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public List<Turma> listarTodas() {
        return repository.findAll();
    }

    public Optional<Turma> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Turma> listarAtivas() {
        return repository.findByAtivo(true);
    }

    public List<Turma> listarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public Turma salvar(Turma turma) {
        return repository.save(turma);
    }

    public Turma atualizar(Long id, Turma dados) {
        Turma existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma nao encontrada: " + id));
        existente.setNome(dados.getNome());
        existente.setAno(dados.getAno());
        existente.setCursoId(dados.getCursoId());
        existente.setDisciplinaId(dados.getDisciplinaId());
        existente.setProfessorId(dados.getProfessorId());
        existente.setAtivo(dados.isAtivo());
        return repository.save(existente);
    }

    public void desativar(Long id) {
        Turma existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma nao encontrada: " + id));
        existente.setAtivo(false);
        repository.save(existente);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public Optional<Turma> buscarPorIdEnriquecido(Long id) {
        Optional<Turma> optional = repository.findById(id);

        optional.ifPresent(turma -> {

            try {
                Map<String, Object> curso = restTemplate.getForObject(
                    "http://localhost:8083/api/cursos/" + turma.getCursoId(),
                    Map.class
                );
                if (curso != null) turma.setNomeCurso((String) curso.get("nome"));
            } catch (Exception e) {
                turma.setNomeCurso("indisponível");
            }

            try {
                Map<String, Object> professor = restTemplate.getForObject(
                    "http://localhost:8085/api/professores/" + turma.getProfessorId(),
                    Map.class
                );
                if (professor != null) turma.setNomeProfessor((String) professor.get("nome"));
            } catch (Exception e) {
                turma.setNomeProfessor("indisponível");
            }
        });

        return optional;
    }
}