package com.exemplo.crudmongo.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import com.exemplo.crudmongo.Model.Usuario;
import com.exemplo.crudmongo.config.security.JwtUtil;
import com.exemplo.crudmongo.service.UsuarioService;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UsuarioService usuarioService;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UsuarioService usuarioService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {
        try {
            String username = body.get("username");
            String password = body.get("password");
    
            Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
            );
    
            String role = auth.getAuthorities().stream()
                .findFirst()
                .map(a -> a.getAuthority().replace("ROLE_", ""))
                .orElse("USER");
    
            String token = jwtUtil.generateToken(username, role);
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            response.put("role", role);
            return response;
        } catch (Exception e) {
            throw new RuntimeException("Erro no login: " + e.getMessage());
        }
    } 

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody Usuario usuario) {
        try {
            usuarioService.salvar(usuario);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Usuário registrado com sucesso");
            return response;
        } catch (Exception e) {
            throw new RuntimeException("Erro no registro: " + e.getMessage());
        }
    }
}
