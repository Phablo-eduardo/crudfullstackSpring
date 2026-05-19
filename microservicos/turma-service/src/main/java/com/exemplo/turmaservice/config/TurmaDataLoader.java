package com.exemplo.turmaservice.config;

import com.exemplo.turmaservice.model.Turma;
import com.exemplo.turmaservice.repository.TurmaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Carrega dados iniciais no banco H2 ao subir o microservico.
 */
@Configuration
public class TurmaDataLoader {

    @Bean
    CommandLineRunner carregarDados(TurmaRepository repository) {
        return args -> {
            repository.save(new Turma("TADS", 2024, 5L, 5L, 2L, true));
            repository.save(new Turma("S.O", 2025, 3L, 3L, 3L, true));
            repository.save(new Turma("Banco de Dados", 2026, 2L, 1L, 2L, false));
            System.out.println("[turma-service] Dados iniciais carregados.");
        };
    }
}
