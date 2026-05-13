package com.exemplo.crudmongo.config;

import com.exemplo.crudmongo.Model.Usuario;
import com.exemplo.crudmongo.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.github.javafaker.Faker;

import java.util.Locale;

@Configuration
public class UsuarioDataLoader {

    @Bean
    CommandLineRunner loadPessoaDatabase(UsuarioRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Faker faker = new Faker(new Locale("pt-BR"));

                for (int i = 0; i < 200; i++) {
                    Usuario pessoa = new Usuario();
                    pessoa.setNome(faker.name().fullName());
                    pessoa.setIdade(faker.number().numberBetween(18, 80));
                    pessoa.setEmail(faker.internet().emailAddress());
                    pessoa.setAtivo(faker.bool().bool());
                    repository.save(pessoa);
                }

                System.out.println("✅ Banco de pessoas populado com 200 registros!");
            } else {
                System.out.println("ℹ️ Banco de pessoas já contém dados, não foi necessário repopular.");
            }
        };
    }
}
