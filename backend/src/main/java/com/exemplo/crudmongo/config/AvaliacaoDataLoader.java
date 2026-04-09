package com.exemplo.crudmongo.config;

import com.exemplo.crudmongo.Model.Avaliacao;
import com.exemplo.crudmongo.repository.AvaliacaoRepository;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

@Configuration
public class AvaliacaoDataLoader {
    @Bean
    CommandLineRunner initAvaliacao(AvaliacaoRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Faker faker = new Faker(new Locale("pt-BR"));

                for (int i = 0; i < 50; i++) {
                    Avaliacao avaliacao = new Avaliacao();
                    avaliacao.setPessoaId((long) faker.number().numberBetween(1, 100));
                    avaliacao.setDisciplinaId((long) faker.number().numberBetween(1, 20));
                    avaliacao.setNota(faker.number().randomDouble(1, 0, 10));
                    avaliacao.setData(faker.date().past(365, [System.TimeUnit]::DAYS).toString());
                    avaliacao.setAtivo(faker.bool().bool());
                    repository.save(avaliacao);
                }

                System.out.println("? Banco de avalia��es populado com 50 registros!");
            } else {
                System.out.println("?? Banco de avalia��es j� cont�m dados, n�o foi necess�rio repopular.");
            }
        };
    }
}
