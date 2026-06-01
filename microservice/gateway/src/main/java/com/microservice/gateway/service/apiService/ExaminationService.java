package com.microservice.gateway.service.apiService;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.microservice.gateway.model.ExaminationReference;

@Service
public class ExaminationService {

    private final RestClient restClient;

    public ExaminationService(RestClient.Builder builder,
                              @Value("${services.examination.base-url:http://examination:8084}") String baseUrl) {
        this.restClient = builder.baseUrl(baseUrl).build();
    }

    public List<ExaminationReference> listAllExaminations() {
        ExaminationReference[] items = restClient.get()
                .uri("/api/examination")
                .retrieve()
                .body(ExaminationReference[].class);

        return items == null ? List.of() : Arrays.asList(items);
    }

    public ExaminationReference getExaminationById(Long id) {
        return restClient.get()
                .uri("/api/examination/{id}", id)
                .retrieve()
                .body(ExaminationReference.class);
    }

    public ExaminationReference createExamination(ExaminationReference item) {
        return restClient.post()
                .uri("/api/examination")
                .contentType(MediaType.APPLICATION_JSON)
                .body(item)
                .retrieve()
                .body(ExaminationReference.class);
    }

    public ExaminationReference updateExamination(Long id, ExaminationReference item) {
        return restClient.put()
                .uri("/api/examination/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(item)
                .retrieve()
                .body(ExaminationReference.class);
    }

    public void deleteExamination(Long id) {
        restClient.delete()
                .uri("/api/examination/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
