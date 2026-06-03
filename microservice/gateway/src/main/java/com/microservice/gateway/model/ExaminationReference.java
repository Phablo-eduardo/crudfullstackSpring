package com.microservice.gateway.model;

import java.time.LocalDateTime;

public record ExaminationReference(
        Long id,
        Long disciplineId,
        String name,
        String type,
        LocalDateTime examDate,
        Boolean active,
        LocalDateTime createdAt) {
}
