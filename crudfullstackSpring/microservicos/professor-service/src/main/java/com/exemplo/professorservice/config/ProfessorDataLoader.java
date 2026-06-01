package com.exemplo.professorservice.config;

import com.exemplo.professorservice.model.Professor;
import com.exemplo.professorservice.repository.ProfessorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProfessorDataLoader {

    @Bean
    CommandLineRunner carregarDados(ProfessorRepository repository) {
        return args -> {
            repository.save(new Professor("Carlos Andrade", "carlos@email.com", "Banco de Dados", 1L, true));
            repository.save(new Professor("Fernanda Lima", "fernanda@email.com", "Engenharia de Software", 1L, true));
            repository.save(new Professor("Ricardo Melo", "ricardo@email.com", "Inteligencia Artificial", 2L, true));
            repository.save(new Professor("Patricia Nunes", "patricia@email.com", "Redes de Computadores", 2L, false));
            System.out.println("✅ [professor-service] Dados iniciais carregados.");
        };
    }
}