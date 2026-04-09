package com.exemplo.crudmongo.config;

import com.exemplo.crudmongo.Model.Avaliacao;
import com.exemplo.crudmongo.repository.AvaliacaoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.github.javafaker.Faker;

import java.time.LocalDate;
import java.util.Locale;
@Configuration
public class AvaliacaoDataLoader {

    @Bean
    CommandLineRunner loadAvaliacaoDatabase(AvaliacaoRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Faker faker = new Faker(new Locale("pt-BR"));

                for (int i = 0; i < 200; i++) {
                    Avaliacao avaliacao = new Avaliacao();
                    avaliacao.setPessoaId(faker.number().numberBetween(10000L, 100000L));
                    avaliacao.setDisciplinaId(faker.number().numberBetween(1L, 50L));
                    avaliacao.setNota(faker.number().randomDouble(1, 0, 10));
                    avaliacao.setData(faker.date().past(30, TimeUnit.DAYS).toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
                    avaliacao.setAtivo(faker.bool().bool());
                    repository.save(avaliacao);
                }

                System.out.println("✅ Banco de avaliações populado com 200 registros!");
            } else {
                System.out.println("ℹ️ Banco de avaliações já contém dados, não foi necessário repopular.");
            }
        };
    }



    
}
