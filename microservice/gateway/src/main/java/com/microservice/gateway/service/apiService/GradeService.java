package com.microservice.gateway.service.apiService;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.microservice.gateway.model.GradeReference;

@Service
public class GradeService {

    private final RestClient restClient;

    public GradeService(RestClient.Builder builder,
                        @Value("${services.grade.base-url:http://localhost:8085}") String baseUrl) {
        this.restClient = builder.baseUrl(baseUrl).build();
    }

    public List<GradeReference> listAllGrades() {
        GradeReference[] items = restClient.get()
                .uri("/api/grade")
                .retrieve()
                .body(GradeReference[].class);

        return items == null ? List.of() : Arrays.asList(items);
    }

    public GradeReference getGradeById(Long id) {
        return restClient.get()
                .uri("/api/grade/{id}", id)
                .retrieve()
                .body(GradeReference.class);
    }

    public GradeReference createGrade(GradeReference item) {
        return restClient.post()
                .uri("/api/grade")
                .contentType(MediaType.APPLICATION_JSON)
                .body(item)
                .retrieve()
                .body(GradeReference.class);
    }

    public GradeReference updateGrade(Long id, GradeReference item) {
        return restClient.put()
                .uri("/api/grade/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(item)
                .retrieve()
                .body(GradeReference.class);
    }

    public void deleteGrade(Long id) {
        restClient.delete()
                .uri("/api/grade/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
