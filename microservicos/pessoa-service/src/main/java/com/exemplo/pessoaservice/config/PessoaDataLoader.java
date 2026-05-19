package com.exemplo.pessoaservice.config;

import com.exemplo.pessoaservice.model.Pessoa;
import com.exemplo.pessoaservice.repository.PessoaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Carrega dados iniciais no banco H2 ao subir o microservico.
 */
@Configuration
public class PessoaDataLoader {

    @Bean
    CommandLineRunner carregarDados(PessoaRepository repository) {
        return args -> {
            repository.save(new Pessoa("Joaquim Pacifico", 25, "joaquim.pacifico@gmail.com", true));
            repository.save(new Pessoa("Antonio Souza", 20, "antonio.souza@gmail.com", true));
            repository.save(new Pessoa("Carlos Lima", 40, "carlos.lima@gmail.com", false));
            System.out.println("[pessoa-service] Dados iniciais carregados.");
        };
    }
}
