package com.exemplo.disciplinaservice.config;

import com.exemplo.disciplinaservice.model.Disciplina;
import com.exemplo.disciplinaservice.repository.DisciplinaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DisciplinaDataLoader {

    @Bean
    CommandLineRunner carregarDados(DisciplinaRepository repository) {
        return args -> {
            repository.save(new Disciplina("Algoritmos", "Logica de programacao", 80, 1L, true));
            repository.save(new Disciplina("Estrutura de Dados", "Listas, filas e arvores", 80, 1L, true));
            repository.save(new Disciplina("Banco de Dados", "SQL e modelagem", 60, 2L, true));
            repository.save(new Disciplina("Engenharia de Software", "UML e processos", 60, 2L, false));
            System.out.println("✅ [disciplina-service] Dados iniciais carregados.");
        };
    }
}