package com.exemplo.professorservice.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.exemplo.professorservice.model.Professor;
import com.exemplo.professorservice.repository.ProfessorRepository;

/**
 * Carrega dados iniciais no banco H2 ao subir o microserviço.
 * Útil para testes e demonstrações.
 */
@Configuration
public class ProfessorDataLoader {

    @Bean
    CommandLineRunner carregarDados(ProfessorRepository repository) {
        return args -> {

            Professor p1 = new Professor();
            p1.setNome("Milton Junior");
            p1.setIdade(40);
            p1.setEmail("milton.junior@gmail.com");
            p1.setArea("Aplicações Backend");
            p1.setAtivo(true);

            Professor p2 = new Professor();
            p2.setNome("Ana júlia Ferreira");
            p2.setIdade(25);
            p2.setEmail("ana.julia@gmail.com");
            p2.setArea("Banco de Dados");
            p2.setAtivo(true);

            Professor p3 = new Professor();
            p3.setNome("Joao Souza");
            p3.setIdade(58);
            p3.setEmail("joao.souza@gmail.com");
            p3.setArea("Redes de Computadores");
            p3.setAtivo(true);

            Professor p4 = new Professor();
            p4.setNome("Ana Maria Silva");
            p4.setIdade(34);
            p4.setEmail("ana.maria@gmail.com");
            p4.setArea("Engenharia de Software");
            p4.setAtivo(false);

            repository.save(p1);
            repository.save(p2);
            repository.save(p3);
            repository.save(p4);

            System.out.println("[professor-service] Dados iniciais carregados.");
        };
    }
}
