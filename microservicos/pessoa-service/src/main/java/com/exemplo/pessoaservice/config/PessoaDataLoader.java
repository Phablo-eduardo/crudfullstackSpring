package com.exemplo.pessoaservice.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.exemplo.pessoaservice.model.Pessoa;
import com.exemplo.pessoaservice.repository.PessoaRepository;

/**
 * Carrega dados iniciais no banco H2 ao subir o microservi o.
 *  til para testes e demonstra  es.
 */
@Configuration
public class PessoaDataLoader {

    @Bean
    CommandLineRunner carregarDados(PessoaRepository repository) {
        return args -> {

            repository.save(new Pessoa(
        "joao@gmail.com",
        20,
        "João",
        true
));

repository.save(new Pessoa(
        "maria@gmail.com",
        25,
        "Maria",
        true
));

repository.save(new Pessoa(
        "carlos@gmail.com",
        30,
        "Julia",
        false
));

repository.save(new Pessoa(
        "ana@gmail.com",
        20,
        "Ana",
        true
));
            System.out.println("? [pessoa-service] Dados iniciais carregados.");
        };
    }
}
