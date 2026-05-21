package com.exemplo.matriculaservice.model;

import jakarta.persistence.*;

/**
 * Entidade Matricula ? pertence exclusivamente a este microservi�o.
 *
 * IMPORTANTE: em microservi�os, N�O usamos @ManyToOne com outras entidades
 * de outros servi�os. Em vez disso, guardamos apenas os IDs (pessoaId, cursoId).
 * A consulta ao nome da pessoa ou curso � feita via chamada REST ao
 * respectivo servi�o, se necess�rio.
 */
@Entity
@Table(name = "matricula")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Refer�ncia ao microservi�o de Pessoas (apenas o ID, sem @ManyToOne)
    private Long pessoaId;

    // Refer�ncia ao microservi�o de Cursos (apenas o ID, sem @ManyToOne)
    private Long cursoId;

    private String dataMatricula;

    private boolean ativo;

     // ← campos novos: não salvam no banco, só existem no JSON de resposta
    @Transient
    private String nomePessoa;

    @Transient
    private String nomeCurso;

    public Matricula() {}

    public Matricula(Long pessoaId, Long cursoId, String dataMatricula, boolean ativo) {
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

   // COLOQUE isso:
public String getNomePessoa() { return nomePessoa; }
public void setNomePessoa(String nomePessoa) { this.nomePessoa = nomePessoa; }

public String getNomeCurso() { return nomeCurso; }
public void setNomeCurso(String nomeCurso) { this.nomeCurso = nomeCurso; }
}
