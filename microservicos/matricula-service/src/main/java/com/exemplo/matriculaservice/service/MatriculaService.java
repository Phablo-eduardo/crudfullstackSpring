package com.exemplo.matriculaservice.service;

import com.exemplo.matriculaservice.model.Matricula;
import com.exemplo.matriculaservice.repository.MatriculaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;        // ← adiciona esse import
import java.util.Optional;

@Service
public class MatriculaService {

    private final MatriculaRepository repository;
    private final RestTemplate restTemplate;

    public MatriculaService(MatriculaRepository repository, RestTemplate restTemplate) {
    this.repository = repository;      // ← linha 19, corrige aqui
    this.restTemplate = restTemplate;
}

    // ... todos os métodos existentes permanecem iguais ...

    /** Busca matrícula enriquecida com nome da pessoa e do curso */  // ← adiciona esse método no final
    public Optional<Matricula> buscarPorIdEnriquecido(Long id) {
        Optional<Matricula> optional = repository.findById(id);

        optional.ifPresent(matricula -> {

            try {
                Map<String, Object> pessoa = restTemplate.getForObject(
                    "http://localhost:8082/api/pessoas/" + matricula.getPessoaId(),
                    Map.class
                );
                if (pessoa != null) matricula.setNomePessoa((String) pessoa.get("nome"));
            } catch (Exception e) {
                matricula.setNomePessoa("indisponível");
            }

            try {
                Map<String, Object> curso = restTemplate.getForObject(
                    "http://localhost:8083/api/cursos/" + matricula.getCursoId(),
                    Map.class
                );
                if (curso != null) matricula.setNomeCurso((String) curso.get("nome"));
            } catch (Exception e) {
                matricula.setNomeCurso("indisponível");
            }
        });

        return optional;
    }

    public List<Matricula> listarTodas() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarTodas'");
    }

    public List<Matricula> listarPorPessoa(Long pessoaId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarPorPessoa'");
    }

    public List<Matricula> listarPorCurso(Long cursoId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarPorCurso'");
    }

    public Matricula salvar(Matricula matricula) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'salvar'");
    }

    public Object atualizar(Long id, Matricula matricula) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atualizar'");
    }

    public void desativar(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'desativar'");
    }

    public void excluir(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'excluir'");
    }
}