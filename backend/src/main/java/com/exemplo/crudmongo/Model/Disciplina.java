package com.exemplo.crudmongo.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity(name = "disciplinas")
@Table(name = "tb_disciplinas")
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Double cargaHoraria;
}
