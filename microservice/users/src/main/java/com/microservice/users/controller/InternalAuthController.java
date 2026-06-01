package com.microservice.users.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.microservice.users.service.UserService;
import java.util.Map;


@RestController
@RequestMapping("/api/auth")
public class InternalAuthController {
    private final UserService userService;

    public InternalAuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verify(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        // Valida diretamente usando seu service
        if (userService.checkCredentials(username, password)) {
            String role = userService.getUserRole(username);
            return ResponseEntity.ok(Map.of(
                    "username", username,
                    "role", role,
                    "valid", true));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuário ou senha inválidos");
    }
}
