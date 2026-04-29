package com.exemplo.crudmongo.controller;

import com.exemplo.crudmongo.Model.Turma;
import com.exemplo.crudmongo.service.TurmaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para a entidade Turma.
 */
@RestController               // Retorna JSON automaticamente
@RequestMapping("/turmas")    // Endpoint base
@CrossOrigin(origins = "*")   // Libera CORS para qualquer origem
public class TurmaController {

    @Autowired
    private final TurmaService service; // Lógica de negócio delegada ao service

    // Injeção via construtor
    public TurmaController(TurmaService service) {
        this.service = service;
    }

    // GET /turmas — lista todas as turmas
    @GetMapping
    public List<Turma> listar() {
        return service.listarTodas();
    }

    // POST /turmas — cria uma nova turma
    @PostMapping
    public Turma criar(@RequestBody Turma turma) {
        return service.salvar(turma);
    }

    // PUT /turmas/{id} — atualiza turma pelo ID
    @PutMapping("/{id}")
    public Turma atualizar(@PathVariable Long id,
                           @RequestBody Turma turma) {
        return service.atualizar(id, turma);
    }

    // DELETE /turmas/{id} — remove turma pelo ID
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.delete(id);
    }
}
