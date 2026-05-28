package com.exemplo.matriculaservice.service;

import com.exemplo.matriculaservice.model.Matricula;
import com.exemplo.matriculaservice.repository.MatriculaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class MatriculaService {

    private final MatriculaRepository repository;
    private final RestTemplate restTemplate;

    @Value("${pessoa.service.url:http://localhost:8082}")
    private String pessoaServiceUrl;

    @Value("${curso.service.url:http://localhost:8083}")
    private String cursoServiceUrl;

    public MatriculaService(MatriculaRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public List<Matricula> listarTodas() {
        return repository.findAll();
    }

    public Optional<Matricula> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Matricula> listarPorPessoa(Long pessoaId) {
        return repository.findByPessoaId(pessoaId);
    }

    public List<Matricula> listarPorCurso(Long cursoId) {
        return repository.findByCursoId(cursoId);
    }

    public Matricula salvar(Matricula matricula) {
        return repository.save(matricula);
    }

    public Matricula atualizar(Long id, Matricula dados) {
        Matricula existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matrícula não encontrada: " + id));
        existente.setPessoaId(dados.getPessoaId());
        existente.setCursoId(dados.getCursoId());
        existente.setDataMatricula(dados.getDataMatricula());
        existente.setAtivo(dados.isAtivo());
        return repository.save(existente);
    }

    public void desativar(Long id) {
        Matricula existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matrícula não encontrada: " + id));
        existente.setAtivo(false);
        repository.save(existente);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public Optional<Matricula> buscarPorIdEnriquecido(Long id) {
        Optional<Matricula> optional = repository.findById(id);

        optional.ifPresent(matricula -> {

            try {
                Map<String, Object> pessoa = restTemplate.getForObject(
                    pessoaServiceUrl + "/api/pessoas/" + matricula.getPessoaId(),
                    Map.class
                );
                matricula.setNomePessoa(
                    pessoa != null ? (String) pessoa.get("nome") : "indisponível"
                );
            } catch (Exception e) {
                matricula.setNomePessoa("indisponível");
            }

            try {
                Map<String, Object> curso = restTemplate.getForObject(
                    cursoServiceUrl + "/api/cursos/" + matricula.getCursoId(),
                    Map.class
                );
                matricula.setNomeCurso(
                    curso != null ? (String) curso.get("nome") : "indisponível"
                );
            } catch (Exception e) {
                matricula.setNomeCurso("indisponível");
            }
        });

        return optional;
    }
}