package com.microservice.gateway.service.apiService;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.microservice.gateway.model.UserReference;

@Service
public class UserService {

    private final RestClient restClient;

    public UserService(RestClient.Builder builder,
                       @Value("${services.users.base-url:http://localhost:8081}") String usersBaseUrl) {
        this.restClient = builder.baseUrl(usersBaseUrl).build();
    }

    public List<UserReference> listAllUsers() {
        UserReference[] users = restClient.get()
                .uri("/api/users")
                .retrieve()
                .body(UserReference[].class);

        return users == null ? List.of() : Arrays.asList(users);
    }

    public UserReference getUserById(Long id) {
        return restClient.get()
                .uri("/api/users/{id}", id)
                .retrieve()
                .body(UserReference.class);
    }

    public UserReference createUser(UserReference user) {
        return restClient.post()
                .uri("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .body(user)
                .retrieve()
                .body(UserReference.class);
    }

    public UserReference updateUser(Long id, UserReference user) {
        return restClient.put()
                .uri("/api/users/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(user)
                .retrieve()
                .body(UserReference.class);
    }

    public void deleteUser(Long id) {
        restClient.delete()
                .uri("/api/users/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}