package com.exemplo.cursoservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidade Curso ? pertence exclusivamente a este microservio.
 *
 * IMPORTANTE: em microservios, NO usamos @ManyToOne com outras entidades
 * de outros servios. Em vez disso, guardamos apenas os IDs (pessoaId, cursoId).
 * A consulta ao nome da pessoa ou curso feita via chamada REST ao
 * respectivo servio, se necessrio.
 */
@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Refer�ncia ao microservi�o de Pessoas (apenas o ID, sem @ManyToOne)
    private Long pessoaId;

    // Refer�ncia ao microservi�o de Cursos (apenas o ID, sem @ManyToOne)
    private Long cursoId;

    private String dataMatricula;

    private boolean ativo;

    public Curso() {}

    public Curso(Long pessoaId, Long cursoId, String dataMatricula, boolean ativo) {
        this.pessoaId = pessoaId;
        this.cursoId = cursoId;
        this.dataMatricula = dataMatricula;
        this.ativo = ativo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPessoaId() { return pessoaId; }
    public void setPessoaId(Long pessoaId) { this.pessoaId = pessoaId; }
    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }
    public String getDataMatricula() { return dataMatricula; }
    public void setDataMatricula(String dataMatricula) { this.dataMatricula = dataMatricula; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}
