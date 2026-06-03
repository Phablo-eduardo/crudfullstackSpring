package com.microservice.gateway.model;

import java.time.LocalDateTime;

public record UserReference(
        Long id,
        String username,
        String email,
        String password,
        String name,
        Integer age,
        String role,
        Boolean active,
        LocalDateTime createdAt) {
}