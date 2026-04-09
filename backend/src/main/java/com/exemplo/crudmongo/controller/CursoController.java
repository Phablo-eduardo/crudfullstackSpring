package com.exemplo.crudmongo.controller;

import com.exemplo.crudmongo.Model.Curso;
import com.exemplo.crudmongo.service.CursoService;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;

import java.util.List;

@RestController 
@RequestMapping("/api/curso") 
@CrossOrigin(origins = "*") 

public class CursoController {
     private final CursoService service; 

   
    public CursoController(CursoService service) {
        this.service = service;
    }

  
    @GetMapping
    public List<Curso> listar() {
        return service.listarTodas();
    }

    // Buscar cursos por nome (ex: /cursos/nome?valor=joao)
    @GetMapping("/nome")
    public List<Curso> buscarPorNome(@RequestParam("valor") String nome) {
        return service.buscarPorNome(nome);
    }

    // Paginação (ex: /cursos/pagina?numero=0&tamanho=10)
    @GetMapping("/pagina")
    public Page<Curso> listarPaginado(@RequestParam(defaultValue = "0") int numero,
                                       @RequestParam(defaultValue = "10") int tamanho) {
        return service.listarPaginado(numero, tamanho);
    }

    @PostMapping
    public Curso criar(@RequestBody Curso curso) {
        return service.salvar(curso);
    }

 
    @PutMapping("/{id}")
    public Curso atualizar(@PathVariable Long id, 
    @RequestBody Curso curso) {
        return service.atualizar(id, curso);
    }

   
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}