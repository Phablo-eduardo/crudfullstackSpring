package com.microservice.gateway.service.apiService;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.microservice.gateway.model.DisciplineReference;

@Service
public class DisciplineService {

    private final RestClient restClient;

    public DisciplineService(RestClient.Builder builder,
                             @Value("${services.discipline.base-url:http://discipline:8083}") String baseUrl) {
        this.restClient = builder.baseUrl(baseUrl).build();
    }

    public List<DisciplineReference> listAllDisciplines() {
        DisciplineReference[] items = restClient.get()
                .uri("/api/discipline")
                .retrieve()
                .body(DisciplineReference[].class);

        return items == null ? List.of() : Arrays.asList(items);
    }

    public DisciplineReference getDisciplineById(Long id) {
        return restClient.get()
                .uri("/api/discipline/{id}", id)
                .retrieve()
                .body(DisciplineReference.class);
    }

    public DisciplineReference createDiscipline(DisciplineReference item) {
        return restClient.post()
                .uri("/api/discipline")
                .contentType(MediaType.APPLICATION_JSON)
                .body(item)
                .retrieve()
                .body(DisciplineReference.class);
    }

    public DisciplineReference updateDiscipline(Long id, DisciplineReference item) {
        return restClient.put()
                .uri("/api/discipline/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(item)
                .retrieve()
                .body(DisciplineReference.class);
    }

    public void deleteDiscipline(Long id) {
        restClient.delete()
                .uri("/api/discipline/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
