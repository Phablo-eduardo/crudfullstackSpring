package com.exemplo.gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class FallbackController {

    @GetMapping("/fallback/cursos")
    public Map<String, Object> cursosFallback() {
        return Map.of(
                "status", 503,
                "servico", "curso-service",
                "mensagem", "O serviço de cursos está indisponível."
        );
    }

    @GetMapping("/fallback/pessoas")
    public Map<String, Object> pessoasFallback() {
        return Map.of(
                "status", 503,
                "servico", "pessoa-service",
                "mensagem", "O serviço de pessoas está indisponível."
        );
    }

    @GetMapping("/fallback/matriculas")
    public Map<String, Object> matriculasFallback() {
        return Map.of(
                "status", 503,
                "servico", "matricula-service",
                "mensagem", "O serviço de matrículas está indisponível."
        );
    }

    @GetMapping("/fallback/disciplinas")
    public Map<String, Object> disciplinasFallback() {
        return Map.of(
                "status", 503,
                "servico", "disciplina-service",
                "mensagem", "O serviço de disciplinas está indisponível."
        );
    }

    @GetMapping("/fallback/professores")
    public Map<String, Object> professoresFallback() {
        return Map.of(
                "status", 503,
                "servico", "professor-service",
                "mensagem", "O serviço de professores está indisponível."
        );
    }

    @GetMapping("/fallback/turmas")
    public Map<String, Object> turmasFallback() {
        return Map.of(
                "status", 503,
                "servico", "turma-service",
                "mensagem", "O serviço de turmas está indisponível."
        );
    }
}