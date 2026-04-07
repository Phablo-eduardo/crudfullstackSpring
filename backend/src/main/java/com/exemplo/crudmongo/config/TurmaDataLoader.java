package com.exemplo.crudmongo.config;

import com.exemplo.crudmongo.Model.Turma;
import com.exemplo.crudmongo.repository.TurmaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.github.javafaker.Faker;

import java.util.Year;
import java.util.Locale;

@Configuration
public class TurmaDataLoader {

    @Bean
    CommandLineRunner loadTurmaDatabase(TurmaRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Faker faker = new Faker(new Locale("pt-BR"));
                
                int anoAtual = Year.now().getValue();

                for (int i = 0; i < 200; i++) {
                    Turma turma = new Turma();
                    turma.setNome(faker.educator().course());
                    turma.setAno(faker.number().numberBetween(anoAtual - 10, anoAtual  + 1));
                    turma.setAtivo(faker.bool().bool());
                    repository.save(turma);
                }

                System.out.println("✅ Banco de turmas populado com 200 registros!");
            } else {
                System.out.println("ℹ️ Banco de turmas já contém dados, não foi necessário repopular.");
            }
        };
    }
}
