package com.exemplo.matriculaservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

/**
 * =====================================================
 * MICROSERVIÇO: matricula-service
 * =====================================================
 * ...comentários existentes permanecem...
 * =====================================================
 */
@SpringBootApplication
public class MatriculaServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MatriculaServiceApplication.class, args);
    }

    // ← só adiciona isso:
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}