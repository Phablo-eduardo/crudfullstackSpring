package com.university.monolith.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.http.ResponseEntity;
import com.university.monolith.service.UserService;
import com.university.monolith.config.helpers.JwtUtil;
import com.university.monolith.model.Users;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authenticationManager, UserService userService, JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(401).body(new AuthResponse("", "Invalid credentials"));
        }

        Users user = userService.findByUsername(request.getUsername());
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return ResponseEntity.ok(new AuthResponse(token, "Bearer"));
    }

    @GetMapping("/login/example")
    public AuthRequest exampleLogin() {
        AuthRequest loginExample = new AuthRequest();
        loginExample.setUsername("student1");
        loginExample.setPassword("password123");
        return loginExample;
    }

    @PostMapping("/register")
    public ResponseEntity<Users> register(@RequestBody Users user) {
        Users saved = userService.saveUser(user);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/register/example")
    public Users exampleRegister() {
        Users registerExample = new Users();
        registerExample.setUsername("newstudent");
        registerExample.setEmail("newstudent@example.com");
        registerExample.setPassword("password123");
        registerExample.setName("New Student");
        registerExample.setAge(19);
        registerExample.setRole("STUDENT");
        registerExample.setActive(true);
        return registerExample;
    }

    public static class AuthRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class AuthResponse {
        private String token;
        private String type;

        public AuthResponse() {}
        public AuthResponse(String token, String type) {
            this.token = token;
            this.type = type;
        }

        public String getToken() { return token; }
        public void setToken(String token) { this.token = token; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
    }

}
