package com.exemplo.turmaservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "turma")
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigo;
    private String semestre;

    // referencias externas — apenas IDs, sem @ManyToOne
    private Long disciplinaId;
    private Long professorId;

    private Integer vagas;
    private boolean ativo;

    public Turma() {}

    public Turma(String codigo, String semestre, Long disciplinaId, Long professorId, Integer vagas, boolean ativo) {
        this.codigo = codigo;
        this.semestre = semestre;
        this.disciplinaId = disciplinaId;
        this.professorId = professorId;
        this.vagas = vagas;
        this.ativo = ativo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public Long getDisciplinaId() { return disciplinaId; }
    public void setDisciplinaId(Long disciplinaId) { this.disciplinaId = disciplinaId; }
    public Long getProfessorId() { return professorId; }
    public void setProfessorId(Long professorId) { this.professorId = professorId; }
    public Integer getVagas() { return vagas; }
    public void setVagas(Integer vagas) { this.vagas = vagas; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}