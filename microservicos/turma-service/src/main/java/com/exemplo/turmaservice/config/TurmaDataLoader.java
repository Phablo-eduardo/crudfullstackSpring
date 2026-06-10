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
            repository.save(new Turma("TADS", 2025, 1L, 1L, 1L, true)); // curso: Sistemas, professor: Milton Jr
            repository.save(new Turma("S.O", 2025, 3L, 2L, 2L, true)); // curso: Redes, professor: Alberto
            repository.save(new Turma("Banco de Dados", 2026, 2L, 3L, 3L, false)); // curso: ADS, professor: Wanderson
            System.out.println("[turma-service] Dados iniciais carregados.");
        };
    }
}
