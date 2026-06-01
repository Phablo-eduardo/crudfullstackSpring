package com.exemplo.pessoaservice.config;

import com.exemplo.pessoaservice.model.Pessoa;
import com.exemplo.pessoaservice.repository.PessoaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PessoaDataLoader {

    @Bean
    CommandLineRunner carregarDados(PessoaRepository repository) {
        return args -> {
            repository.save(new Pessoa("Ana Silva", "ana@email.com", "111.111.111-11", true));
            repository.save(new Pessoa("Bruno Costa", "bruno@email.com", "222.222.222-22", true));
            repository.save(new Pessoa("Carla Souza", "carla@email.com", "333.333.333-33", true));
            repository.save(new Pessoa("Diego Lima", "diego@email.com", "444.444.444-44", false));
            System.out.println("✅ [pessoa-service] Dados iniciais carregados.");
        };
    }
}