package com.exemplo.matriculaservice.dto;

import jakarta.persistence.Transient;

public class MatriculaDetalhadaDTO {

    private Long id;
    private Long pessoaId;
    private Long cursoId;
    private String dataMatricula;
    private boolean ativo;

    private String nomePessoa;
    private String nomeCurso;

    public MatriculaDetalhadaDTO(
            Long id,
            Long pessoaId,
            Long cursoId,
            String dataMatricula,
            boolean ativo,
            String nomePessoa,
            String nomeCurso) {
        this.id = id;
        this.pessoaId = pessoaId;
        this.cursoId = cursoId;
        this.dataMatricula = dataMatricula;
        this.ativo = ativo;
        this.nomePessoa = nomePessoa;
        this.nomeCurso = nomeCurso;
    }

    // getters
    public Long getId() {
        return id;
    }

    public Long getPessoaId() {
        return pessoaId;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public String getDataMatricula() {
        return dataMatricula;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public String getNomePessoa() {
        return nomePessoa;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

}
