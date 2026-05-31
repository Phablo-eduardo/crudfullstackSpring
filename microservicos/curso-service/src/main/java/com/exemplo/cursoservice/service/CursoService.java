package com.exemplo.cursoservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.exemplo.cursoservice.model.Curso;
import com.exemplo.cursoservice.repository.CursoRepository;

/**
 * Camada de negócio do microserviço de Cursos.
 * Toda a lógica de negócio fica aqui — o controller só delega.
 */
@Service
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    /** Lista todos os cursos */
    public List<Curso> listarTodas() {
        return repository.findAll();
    }

    /** Busca um curso pelo ID */
    public Optional<Curso> buscarPorId(Long id) {
        return repository.findById(id);
    }

    /** Lista matr�culas de uma pessoa espec�fica */
    public List<Curso> listarPorPessoa(Long pessoaId) {
        return repository.findByPessoaId(pessoaId);
    }

    /** Lista matrculas de um curso especfico */
    public List<Curso> listarPorCurso(Long cursoId) {
        return repository.findByCursoId(cursoId);
    }

    /** Cria um novo curso */
    public Curso salvar(Curso curso) {
        return repository.save(curso);
    }

    /** Atualiza um curso existente */
    public Optional<Curso> atualizar(Long id, Curso dados) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setPessoaId(dados.getPessoaId());
                    existente.setCursoId(dados.getCursoId());
                    existente.setDataMatricula(dados.getDataMatricula());
                    existente.setAtivo(dados.isAtivo());
                    return repository.save(existente);
                });
    }


    /** Desativa um curso (soft delete) */
    public boolean desativar(Long id) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setAtivo(false);
                    repository.save(existente);
                    return true;
                })
                .orElse(false);
    }

    /** Remove permanentemente um curso */
    public boolean excluir(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
