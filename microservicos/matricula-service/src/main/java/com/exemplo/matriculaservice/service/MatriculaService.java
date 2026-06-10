package com.exemplo.matriculaservice.service;

import com.exemplo.matriculaservice.dto.MatriculaDetalhadaDTO;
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

    public Optional<MatriculaDetalhadaDTO> buscarPorIdEnriquecido(Long id) {
        Optional<Matricula> optional = repository.findById(id);

        if (optional.isEmpty()) {
            return Optional.empty();
        }

        Matricula matricula = optional.get();

        // Busca nome da pessoa
        String nomePessoa;
        try {
            Map<String, Object> pessoa = restTemplate.getForObject(
                    pessoaServiceUrl + "/api/pessoas/" + matricula.getPessoaId(),
                    Map.class);
            nomePessoa = (pessoa != null) ? (String) pessoa.get("nome") : "indisponível";
        } catch (Exception e) {
            nomePessoa = "indisponível";
        }

        // Busca nome do curso
        String nomeCurso;
        try {
            Map<String, Object> curso = restTemplate.getForObject(
                    cursoServiceUrl + "/api/cursos/" + matricula.getCursoId(),
                    Map.class);
            nomeCurso = (curso != null) ? (String) curso.get("nome") : "indisponível";
        } catch (Exception e) {
            nomeCurso = "indisponível";
        }

        // Monta e retorna o DTO — a entidade não é modificada
        MatriculaDetalhadaDTO dto = new MatriculaDetalhadaDTO(
                matricula.getId(),
                matricula.getPessoaId(),
                matricula.getCursoId(),
                matricula.getDataMatricula(),
                matricula.isAtivo(),
                nomePessoa,
                nomeCurso);

        return Optional.of(dto);
    }
}