package com.microservice.gateway.model;

import java.time.LocalDateTime;

public record GradeReference(
        Long id,
        Long examinationId,
        Long registerId,
        Double score,
        String letter,
        Boolean passed,
        LocalDateTime createdAt) {
}
