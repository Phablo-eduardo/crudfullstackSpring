package com.exemplo.crudmongo.config;

import com.exemplo.crudmongo.Model.Turma;
import com.exemplo.crudmongo.repository.TurmaRepository;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Locale;

@Configuration
public class TurmaDataLoader {
    @Bean
    CommandLineRunner initTurma(TurmaRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Faker faker = new Faker(new Locale("pt-BR"));

                for (int i = 0; i < 20; i++) {
                    Turma turma = new Turma();
                    turma.setNome("Turma " + faker.letterify("??").toUpperCase());
                    turma.setAno(faker.number().numberBetween(2020, 2026));
                    turma.setAtivo(faker.bool().bool());
                    repository.save(turma);
                }

                System.out.println("? Banco de turmas populado com 20 registros!");
            } else {
                System.out.println("?? Banco de turmas já contém dados, não foi necessário repopular.");
            }
        };
    }
}
