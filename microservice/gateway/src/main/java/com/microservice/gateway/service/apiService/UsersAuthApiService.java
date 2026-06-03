package com.microservice.gateway.service.apiService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class UsersAuthApiService {

    private final RestClient restClient;

    public UsersAuthApiService(RestClient.Builder builder,
            @Value("${services.users.base-url:http://users:8081}") String usersBaseUrl) {
        this.restClient = builder.baseUrl(usersBaseUrl).build();
    }

    public record VerifyUserRequest(String username, String password) {
    }

    public record VerifyUserResponse(String username, String role, Boolean valid) {
    }

    public VerifyUserResponse verifyCredentials(String username, String password) {
        VerifyUserRequest request = new VerifyUserRequest(username, password);

        try {
            return restClient.post()
                    .uri("/api/auth/verify")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .body(VerifyUserResponse.class);

        } catch (Exception e) {
            return new VerifyUserResponse(null, null, false);
        }
    }
}