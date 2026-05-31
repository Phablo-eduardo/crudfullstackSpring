package com.exemplo.cursoservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * =====================================================
 * MICROSERVI�O: curso-service
 * =====================================================
 *
 * Este um servio independente responsvel APENAS
 * pelo gerenciamento de matr�culas.
 *
 * Para executar:
 *   mvn spring-boot:run
 *
 * Acesso:
 *   API:        http://localhost:8083/api/cursos
 *   H2 Console: http://localhost:8083/h2-console
 *
 * =====================================================
 * DIFERENAS em relao ao monolito:
 * =====================================================
 *
 * MONOLITO                        | MICROSERVI�O
 * --------------------------------|----------------------------
 * Uma aplica��o, todas entidades  | Uma aplica��o por entidade
 * Um banco compartilhado          | Banco exclusivo (cursodb)
 * Porta 8080                      | Porta 8083
 * Comunica internamente (chamada  | Comunica via HTTP REST
 *   de mtodo Java)               |   com outros servios
 *
 * =====================================================
 */
@SpringBootApplication
public class CursoServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CursoServiceApplication.class, args);
    }
}
