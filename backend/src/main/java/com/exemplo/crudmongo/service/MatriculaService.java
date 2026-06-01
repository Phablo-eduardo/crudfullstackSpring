package com.exemplo.crudmongo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.exemplo.crudmongo.Model.Matricula;
import com.exemplo.crudmongo.repository.MatriculaRepository;

@Service
public class MatriculaService {

    private final MatriculaRepository repository;

    public MatriculaService(MatriculaRepository repository) {
        this.repository = repository;
    }

    public List<Matricula> listarTodas() {
        return repository.findAll();
    }

    public Matricula salvar(Matricula matricula) {
        return repository.save(matricula);
    }

    public Matricula atualizar(Long id, Matricula novaMatricula) {

        return repository.findById(id)
                .map(matricula -> {

                    matricula.setPessoaId(novaMatricula.getPessoaId());
                    matricula.setCursoId(novaMatricula.getCursoId());
                    matricula.setDataMatricula(novaMatricula.getDataMatricula());
                    matricula.setAtivo(novaMatricula.isAtivo());

                    return repository.save(matricula);

                })
                .orElseThrow(() ->
                        new RuntimeException("Matrícula não encontrada"));
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
