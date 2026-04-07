package com.exemplo.crudmongo.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity(name = "matriculas")
@Table(name = "tb_matriculas")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long pessoaId;
    private Long disciplinaId;
    private String dataMatricula;
    private boolean ativo;
}
