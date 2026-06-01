package com.microservice.gateway.model;

import java.time.LocalDateTime;

public record CourseReference(
        Long id,
        String name,
        Integer academicHours,
        boolean active,
        LocalDateTime createdAt) {
}
