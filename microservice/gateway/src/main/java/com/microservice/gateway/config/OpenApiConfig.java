package com.microservice.gateway.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Gateway API",
                version = "v1",
                description = "Documentacao da API do gateway para autenticacao e usuarios.",
                contact = @Contact(name = "Microservice Gateway")
        )
)
public class OpenApiConfig {
}