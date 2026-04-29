package com.exemplo.crudmongo.controller;

import com.exemplo.crudmongo.Model.Disciplina;
import com.exemplo.crudmongo.service.DisciplinaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para a entidade Disciplina.
 */
@RestController                   // Retorna JSON automaticamente
@RequestMapping("/disciplinas")   // Endpoint base
@CrossOrigin(origins = "*")       // Libera CORS para qualquer origem
public class DisciplinaController {

    @Autowired
    private final DisciplinaService service; // Lógica via service, não repository direto

    public DisciplinaController(DisciplinaService service) {
        this.service = service;
    }

    // GET /disciplinas — lista todas
    @GetMapping
    public List<Disciplina> listar() {
        return service.listarTodas();
    }

    // POST /disciplinas — cria nova
    @PostMapping
    public Disciplina criar(@RequestBody Disciplina disciplina) {
        return service.salvar(disciplina);
    }

    // PUT /disciplinas/{id} — atualiza pelo ID
    @PutMapping("/{id}")
    public Disciplina atualizar(@PathVariable Long id,
                                @RequestBody Disciplina disciplina) {
        return service.atualizar(id, disciplina);
    }

    // DELETE /disciplinas/{id} — deleta pelo ID
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id); // service chama repository.deleteById(id)
    }
}