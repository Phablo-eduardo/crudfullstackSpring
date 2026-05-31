package com.exemplo.cursoservice.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.exemplo.cursoservice.model.Curso;
import com.exemplo.cursoservice.repository.CursoRepository;

/**
 * Carrega dados iniciais no banco H2 ao subir o microservio.
 *til para testes e demonstraes.
 */
@Configuration
public class CursoDataLoader {

    @Bean
    CommandLineRunner carregarDados(CursoRepository repository) {
        return args -> {
            repository.save(new Curso(1L, 1L, "2024-05-28", true));
            repository.save(new Curso(2L, 2L, "2024-05-28", true));
            System.out.println(" [curso-service] Dados iniciais carregados.");
        };
    }
}
