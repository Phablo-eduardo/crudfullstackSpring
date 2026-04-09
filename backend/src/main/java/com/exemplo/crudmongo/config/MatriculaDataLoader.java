package com.exemplo.crudmongo.config;

import com.exemplo.crudmongo.Model.Matricula;
import com.exemplo.crudmongo.repository.MatriculaRepository;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

@Configuration
public class MatriculaDataLoader {
    @Bean
    CommandLineRunner initMatricula(MatriculaRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Faker faker = new Faker(new Locale("pt-BR"));

                for (int i = 0; i < 100; i++) {
                    Matricula matricula = new Matricula();
                    matricula.setPessoaId((long) faker.number().numberBetween(1, 100));
                    matricula.setCursoId((long) faker.number().numberBetween(1, 50));
                    matricula.setDataMatricula(faker.date().past(365, [System.TimeUnit]::DAYS).toString());
                    matricula.setAtivo(faker.bool().bool());
                    repository.save(matricula);
                }

                System.out.println("? Banco de matr�culas populado com 100 registros!");
            } else {
                System.out.println("?? Banco de matr�culas j� cont�m dados, n�o foi necess�rio repopular.");
            }
        };
    }
}
