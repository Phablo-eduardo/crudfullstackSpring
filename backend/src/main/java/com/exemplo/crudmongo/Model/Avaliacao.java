package com.exemplo.crudmongo.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity(name = "avaliacoes")
@Table(name = "tb_avaliacoes")
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long pessoaId;
    private Long disciplinaId;
    private double nota;
    private String data;
    private boolean ativo;
}
