package com.exemplo.professorservice.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.exemplo.professorservice.model.Professor;
import com.exemplo.professorservice.repository.ProfessorRepository;

@Configuration
public class ProfessorDataLoader {
    
    @Bean
    CommandLineRunner initProfessor(ProfessorRepository repository) {
        return args -> {
            repository.save(new Professor(null, "João Silva", 39 , "JoaoProfessor@gmail.com", "Matemática", true));
            repository.save(new Professor(null, "Maria Souza",48 , "MariaProfessor@gmail.com", "História", true));
        };
    }
}
