package com.microservice.gateway.model;

import java.time.LocalDateTime;

public record RegisterReference(
        Long id,
        Long userId,
        Long courseId,
        LocalDateTime initDate,
        LocalDateTime endDate,
        Boolean active,
        LocalDateTime createdAt) {
}
