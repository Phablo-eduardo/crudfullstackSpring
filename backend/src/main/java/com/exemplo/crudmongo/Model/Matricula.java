package com.exemplo.crudmongo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity(name = "matriculas")
@Table(name = "tb_matriculas")
public class Matricula {

    private Long id;
    private Long pessoaId;
    private Long disciplinaId;
    private String dataMatricula;
    private boolean ativo;
}
