package com.exemplo.turmaservice.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.exemplo.turmaservice.model.Turma;
import com.exemplo.turmaservice.repository.TurmaRepository;

/**
 * Carrega dados iniciais no banco H2 ao subir o microserviço.
 * Útil para testes e demonstrações.
 */
@Configuration
public class TurmaDataLoader {

    @Bean
    CommandLineRunner carregarDados(TurmaRepository repository) {
        return args -> {

            Turma t1 = new Turma();
            t1.setNome("Turma ADS 2026");
            t1.setAnoLetivo(2026);
            t1.setAtivo(true);

            Turma t2 = new Turma();
            t2.setNome("Turma SI 2026");
            t2.setAnoLetivo(2026);
            t2.setAtivo(true);

            Turma t3 = new Turma();
            t3.setNome("Turma CC 2026");
            t3.setAnoLetivo(2026);
            t3.setAtivo(true);

            Turma t4 = new Turma();
            t4.setNome("Turma CD 2025");
            t4.setAnoLetivo(2025);
            t4.setAtivo(false);

            repository.save(t1);
            repository.save(t2);
            repository.save(t3);
            repository.save(t4);

            System.out.println(" [turma-service] Dados iniciais carregados.");
        };
    }
}
