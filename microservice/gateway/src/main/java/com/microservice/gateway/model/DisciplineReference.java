package com.microservice.gateway.model;

import java.time.LocalDateTime;

public record DisciplineReference(
        Long id,
        String name,
        Long courseId,
        Integer academicHours,
        Boolean active,
        LocalDateTime createdAt) {
}
