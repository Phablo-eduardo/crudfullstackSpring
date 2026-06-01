package com.microservice.gateway.service.apiService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class UsersAuthApiService {

    private final WebClient webClient;

    public UsersAuthApiService(WebClient.Builder webClientBuilder,
                               @Value("${services.users.base-url:http://localhost:8081}") String usersBaseUrl) {
        this.webClient = webClientBuilder.baseUrl(usersBaseUrl).build();
    }

    public VerifyUserResponse verifyCredentials(String username, String password) {
        VerifyUserRequest request = new VerifyUserRequest(username, password);

        return webClient.post()
                .uri("/api/auth/verify")
                .bodyValue(request)
                .exchangeToMono(response -> {
                    if (response.statusCode().is2xxSuccessful()) {
                        return response.bodyToMono(VerifyUserResponse.class);
                    }
                    return Mono.just(new VerifyUserResponse(null, null, false));
                })
                .onErrorReturn(new VerifyUserResponse(null, null, false))
                .blockOptional()
                .orElse(new VerifyUserResponse(null, null, false));
    }

    public record VerifyUserRequest(String username, String password) {
    }

    public record VerifyUserResponse(String username, String role, boolean valid) {
    }
}
