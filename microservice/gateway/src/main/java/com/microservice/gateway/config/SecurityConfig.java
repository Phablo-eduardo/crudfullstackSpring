package com.microservice.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationConverter jwtAuthenticationConverter;

    public SecurityConfig(JwtAuthenticationConverter jwtAuthenticationConverter) {
        this.jwtAuthenticationConverter = jwtAuthenticationConverter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/login").permitAll()
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/user").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/user").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/user/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/user/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/course").hasAnyRole("ADMIN", "STUDENT")
                        .requestMatchers(HttpMethod.POST, "/api/course").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/course/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/course/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/discipline").hasAnyRole("ADMIN", "STUDENT", "PROFESSOR")
                        .requestMatchers(HttpMethod.POST, "/api/discipline").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/discipline/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/discipline/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/examination").hasAnyRole("ADMIN", "STUDENT", "PROFESSOR")
                        .requestMatchers(HttpMethod.POST, "/api/examination").hasAnyRole("ADMIN", "PROFESSOR")
                        .requestMatchers(HttpMethod.PUT, "/api/examination/**").hasAnyRole("ADMIN", "PROFESSOR")
                        .requestMatchers(HttpMethod.DELETE, "/api/examination/**").hasAnyRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/grade").hasAnyRole("ADMIN", "STUDENT")
                        .requestMatchers(HttpMethod.POST, "/api/grade").hasAnyRole("ADMIN", "PROFESSOR")
                        .requestMatchers(HttpMethod.PUT, "/api/grade/**").hasAnyRole("ADMIN", "PROFESSOR")
                        .requestMatchers(HttpMethod.DELETE, "/api/grade/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/register").hasAnyRole("ADMIN", "STUDENT")
                        .requestMatchers(HttpMethod.POST, "/api/register").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/register/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/register/**").hasRole("ADMIN")

                        .anyRequest().authenticated())
                .httpBasic(httpBasic -> httpBasic.disable())
                .formLogin(formLogin -> formLogin.disable())
                .oauth2ResourceServer(oauth2 -> oauth2
                    .jwt(jwt -> jwt.jwtAuthenticationConverter(this.jwtAuthenticationConverter))
                )
                .build();
    }
}