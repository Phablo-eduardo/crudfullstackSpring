package com.exemplo.matriculaservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.exemplo.matriculaservice.dto.CursoDto;
import com.exemplo.matriculaservice.dto.MatriculaDetalhadaDto;
import com.exemplo.matriculaservice.dto.PessoaDto;
import com.exemplo.matriculaservice.model.Matricula;
import com.exemplo.matriculaservice.repository.MatriculaRepository;

@Service
public class MatriculaService {

    private final MatriculaRepository repository;
    private final RestTemplate restTemplate;

    public MatriculaService(
            MatriculaRepository repository,
            RestTemplate restTemplate) {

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
                .orElseThrow(() ->
                        new RuntimeException(
                                "Matrícula não encontrada: " + id
                        ));

        existente.setPessoaId(dados.getPessoaId());
        existente.setCursoId(dados.getCursoId());
        existente.setDataMatricula(dados.getDataMatricula());
        existente.setAtivo(dados.isAtivo());

        return repository.save(existente);
    }

    public void desativar(Long id) {

        Matricula existente = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Matrícula não encontrada: " + id
                        ));

        existente.setAtivo(false);

        repository.save(existente);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public MatriculaDetalhadaDto buscarDetalhada(Long id) {

        Matricula matricula = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matrícula não encontrada"));

        PessoaDto pessoa = restTemplate.getForObject(
                "http://localhost:8082/api/pessoas/" + matricula.getPessoaId(),
                PessoaDto.class);

        CursoDto curso = restTemplate.getForObject(
                "http://localhost:8083/api/cursos/" + matricula.getCursoId(),
                CursoDto.class);

        MatriculaDetalhadaDto dto = new MatriculaDetalhadaDto();

        dto.setId(matricula.getId());
        dto.setPessoaId(matricula.getPessoaId());
        dto.setNomePessoa(pessoa.getNome());
        dto.setCursoId(matricula.getCursoId());
        dto.setNomeCurso(curso.getNome());
        dto.setDataMatricula(matricula.getDataMatricula());
        dto.setAtivo(matricula.isAtivo());

        return dto;
    }

}