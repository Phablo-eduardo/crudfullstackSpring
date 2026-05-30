package com.university.monolith.config.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import com.university.monolith.config.helpers.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    @Autowired
    private JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .headers(headers -> headers.frameOptions(frame -> frame.disable()))
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/database/**").permitAll()
                
                
                .requestMatchers(HttpMethod.GET, "/api/courses/**", "/api/course/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/courses/**", "/api/course/**").hasAnyRole("ADMIN", "PROFESSOR")
                .requestMatchers(HttpMethod.PUT, "/api/courses/**", "/api/course/**").hasAnyRole("ADMIN", "PROFESSOR")
                .requestMatchers(HttpMethod.DELETE, "/api/courses/**", "/api/course/**").hasAnyRole("ADMIN", "PROFESSOR")
                
                .requestMatchers(HttpMethod.GET, "/api/disciplines/**", "/api/discipline/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/disciplines/**", "/api/discipline/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/disciplines/**", "/api/discipline/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/disciplines/**", "/api/discipline/**").hasRole("ADMIN")
                
                .requestMatchers(HttpMethod.GET, "/api/registers/**", "/api/register/**").hasAnyRole("ADMIN", "STUDENT")

                .requestMatchers(HttpMethod.POST, "/api/registers/**", "/api/register/**").hasAnyRole("ADMIN", "STUDENT")
                .requestMatchers(HttpMethod.PUT, "/api/registers/**", "/api/register/**").hasAnyRole("ADMIN", "STUDENT")
                .requestMatchers(HttpMethod.DELETE, "/api/registers/**", "/api/register/**").hasRole("ADMIN")
                
                .requestMatchers(HttpMethod.GET, "/api/examinations/**", "/api/examination/**").authenticated()
                .requestMatchers(HttpMethod.POST, "/api/examinations/**", "/api/examination/**").hasAnyRole("ADMIN", "PROFESSOR")
                .requestMatchers(HttpMethod.PUT, "/api/examinations/**", "/api/examination/**").hasAnyRole("ADMIN", "PROFESSOR")
                .requestMatchers(HttpMethod.DELETE, "/api/examinations/**", "/api/examination/**").hasAnyRole("ADMIN", "PROFESSOR")
                
                .requestMatchers(HttpMethod.GET, "/api/grades/**", "/api/grade/**").hasAnyRole("ADMIN", "PROFESSOR")
                .requestMatchers(HttpMethod.POST, "/api/grades/**", "/api/grade/**").hasAnyRole("ADMIN", "PROFESSOR")
                .requestMatchers(HttpMethod.PUT, "/api/grades/**", "/api/grade/**").hasAnyRole("ADMIN", "PROFESSOR")
                .requestMatchers(HttpMethod.DELETE, "/api/grades/**", "/api/grade/**").hasAnyRole("ADMIN", "PROFESSOR")
                
                .requestMatchers(HttpMethod.GET, "/api/users/**", "/api/user/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/users/**", "/api/user/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/users/**", "/api/user/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/users/**", "/api/user/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public FilterRegistrationBean<JwtAuthFilter> jwtFilterRegistration(JwtAuthFilter filter) {
        FilterRegistrationBean<JwtAuthFilter> registration = new FilterRegistrationBean<>(filter);
        registration.setEnabled(false); 
        return registration;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}