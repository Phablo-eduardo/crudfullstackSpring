package com.exemplo.crudmongo.controller;

import com.exemplo.crudmongo.Model.Matricula;
import com.exemplo.crudmongo.service.MatriculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para a entidade Matricula.
 */
@RestController                  // Retorna JSON automaticamente
@RequestMapping("/matriculas")   // Endpoint base
@CrossOrigin(origins = "*")      // Libera CORS para qualquer origem
public class MatriculaController {

    @Autowired
    private final MatriculaService service; // Lógica de negócio delegada ao service

    // Injeção via construtor
    public MatriculaController(MatriculaService service) {
        this.service = service;
    }

    // GET /matriculas — lista todas as matrículas
    @GetMapping
    public List<Matricula> listar() {
        return service.listarTodas();
    }

    // POST /matriculas — cria uma nova matrícula
    @PostMapping
    public Matricula criar(@RequestBody Matricula matricula) {
        return service.salvar(matricula);
    }

    // PUT /matriculas/{id} — atualiza matrícula pelo ID
    @PutMapping("/{id}")
    public Matricula atualizar(@PathVariable Long id,
                               @RequestBody Matricula matricula) {
        return service.atualizar(id, matricula);
    }

    // DELETE /matriculas/{id} — remove matrícula pelo ID
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
