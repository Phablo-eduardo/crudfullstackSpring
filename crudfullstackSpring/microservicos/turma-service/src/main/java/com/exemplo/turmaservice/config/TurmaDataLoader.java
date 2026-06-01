package com.exemplo.turmaservice.config;

import com.exemplo.turmaservice.model.Turma;
import com.exemplo.turmaservice.repository.TurmaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TurmaDataLoader {

    @Bean
    CommandLineRunner carregarDados(TurmaRepository repository) {
        return args -> {
            repository.save(new Turma("ADS-2024-1A", "2024.1", 1L, 1L, 40, true));
            repository.save(new Turma("ADS-2024-1B", "2024.1", 2L, 2L, 35, true));
            repository.save(new Turma("ADS-2024-2A", "2024.2", 3L, 3L, 40, true));
            repository.save(new Turma("ADS-2024-2B", "2024.2", 4L, 4L, 30, false));
            System.out.println("✅ [turma-service] Dados iniciais carregados.");
        };
    }
}