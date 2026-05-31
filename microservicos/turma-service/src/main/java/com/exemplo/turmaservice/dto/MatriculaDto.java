package com.exemplo.turmaservice.dto;

public class MatriculaDto {

    private Long id;

    private Long cursoId;
    private String nomeCurso;

    private Long disciplinaId;
    private String nomeDisciplina;

    private Long professorId;
    private String nomeProfessor;

    private String nome;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    public String getDisciplina() {
        return nomeDisciplina;
    }

    public void setDisciplina(String nomeDisciplina) {
        this.nomeDisciplina = nomeDisciplina;
    }

    public String getProfessor() {
        return nomeProfessor;
    }

    public void setProfessor(String nomeProfessor) {
        this.nomeProfessor = nomeProfessor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
