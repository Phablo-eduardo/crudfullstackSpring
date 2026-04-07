package com.exemplo.crudmongo.service;

import com.exemplo.crudmongo.Model.Matricula;
import com.exemplo.crudmongo.repository.MatriculaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository repository;

    public MatriculaService(MatriculaRepository repository) {
        this.repository = repository;
    }

    public Matricula salvar(Matricula matricula) {
        return repository.save(matricula);
    }

    public List<Matricula> listarTodas() {
        return repository.findAll();
    }

    public Matricula atualizar(@PathVariable Long id, Matricula novaMatricula) {
        repository.findById(id).map(m -> {
            m.setDisciplinaId(novaMatricula.getDisciplinaId());
            m.setPessoaId(novaMatricula.getPessoaId());
            m.setDataMatricula(novaMatricula.getDataMatricula());
            m.setAtivo(novaMatricula.isAtivo());
            return repository.save(m);
        }).orElseThrow(() -> new RuntimeException("Matrícula não encontrada"));
        return novaMatricula;
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}