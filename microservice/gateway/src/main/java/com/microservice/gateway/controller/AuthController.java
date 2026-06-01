package com.microservice.gateway.controller;

import com.microservice.gateway.config.helpers.JwtUtil;
import com.microservice.gateway.service.apiService.UsersAuthApiService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsersAuthApiService usersAuthApiService;
    private final JwtUtil jwtUtil;

    public AuthController(UsersAuthApiService usersAuthApiService, JwtUtil jwtUtil) {
        this.usersAuthApiService = usersAuthApiService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        if (request == null || isBlank(request.username()) || isBlank(request.password())) {
            return ResponseEntity.badRequest().body("username e password sao obrigatorios");
        }

        UsersAuthApiService.VerifyUserResponse verification =
                usersAuthApiService.verifyCredentials(request.username(), request.password());

        if (!verification.valid() || verification.username() == null || verification.role() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Usuario ou senha invalidos");
        }

        String token = jwtUtil.generateToken(verification.username(), verification.role());

        return ResponseEntity.ok(Map.of(
                "token", "Bearer " + token,
                "tokenType", "Bearer",
                "username", verification.username(),
                "role", verification.role()
        ));
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public record LoginRequest(String username, String password) {
    }
}
