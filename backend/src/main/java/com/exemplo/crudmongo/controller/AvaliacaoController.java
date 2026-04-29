package com.exemplo.crudmongo.controller;

import com.exemplo.crudmongo.Model.Avaliacao;
import com.exemplo.crudmongo.service.AvaliacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para a entidade Avaliacao.
 */
@RestController                   // Retorna JSON automaticamente
@RequestMapping("/avaliacoes")    // Endpoint base
@CrossOrigin(origins = "*")       // Libera CORS para qualquer origem
public class AvaliacaoController {

    @Autowired
    private final AvaliacaoService service; // Lógica de negócio delegada ao service

    // Injeção via construtor
    public AvaliacaoController(AvaliacaoService service) {
        this.service = service;
    }

    // GET /avaliacoes — lista todas as avaliações
    @GetMapping
    public List<Avaliacao> listar() {
        return service.listarTodas();
    }

    // POST /avaliacoes — cria uma nova avaliação
    @PostMapping
    public Avaliacao criar(@RequestBody Avaliacao avaliacao) {
        return service.salvar(avaliacao);
    }

    // PUT /avaliacoes/{id} — atualiza avaliação pelo ID
    @PutMapping("/{id}")
    public Avaliacao atualizar(@PathVariable Long id,
                               @RequestBody Avaliacao avaliacao) {
        return service.atualizar(id, avaliacao);
    }
}
