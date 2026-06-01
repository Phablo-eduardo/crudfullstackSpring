package com.microservice.gateway.service.apiService;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.microservice.gateway.model.RegisterReference;

@Service
public class RegisterService {

    private final RestClient restClient;

    public RegisterService(RestClient.Builder builder,
                           @Value("${services.register.base-url:http://localhost:8086}") String baseUrl) {
        this.restClient = builder.baseUrl(baseUrl).build();
    }

    public List<RegisterReference> listAllRegisters() {
        RegisterReference[] items = restClient.get()
                .uri("/api/register")
                .retrieve()
                .body(RegisterReference[].class);

        return items == null ? List.of() : Arrays.asList(items);
    }

    public RegisterReference getRegisterById(Long id) {
        return restClient.get()
                .uri("/api/register/{id}", id)
                .retrieve()
                .body(RegisterReference.class);
    }

    public RegisterReference createRegister(RegisterReference item) {
        return restClient.post()
                .uri("/api/register")
                .contentType(MediaType.APPLICATION_JSON)
                .body(item)
                .retrieve()
                .body(RegisterReference.class);
    }

    public RegisterReference updateRegister(Long id, RegisterReference item) {
        return restClient.put()
                .uri("/api/register/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(item)
                .retrieve()
                .body(RegisterReference.class);
    }

    public void deleteRegister(Long id) {
        restClient.delete()
                .uri("/api/register/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
