package com.exemplo.crudmongo.config;

import com.exemplo.crudmongo.Model.Disciplina;
import com.exemplo.crudmongo.repository.DisciplinaRepository;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Locale;

@Configuration
public class DisciplinaDataLoader {
    @Bean
    CommandLineRunner initDisciplina(DisciplinaRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Faker faker = new Faker(new Locale("pt-BR"));

                for (int i = 0; i < 20; i++) {
                    Disciplina disciplina = new Disciplina();
                    disciplina.setNome(faker.educator().course());
                    disciplina.setAtivo(faker.bool().bool());
                    repository.save(disciplina);
                }

                System.out.println("? Banco de disciplinas populado com 20 registros!");
            } else {
                System.out.println("?? Banco de disciplinas já contém dados, não foi necessário repopular.");
            }
        };
    }
}
