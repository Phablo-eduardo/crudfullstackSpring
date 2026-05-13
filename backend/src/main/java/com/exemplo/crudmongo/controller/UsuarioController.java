package com.exemplo.crudmongo.controller;

import org.springframework.data.domain.Page;

import com.exemplo.crudmongo.Model.Usuario;
import com.exemplo.crudmongo.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pessoas")
@CrossOrigin(origins = "*")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Usuario> listar() {
        return service.listarTodas();
    }

    @PostMapping
    public Usuario criar(@RequestBody Usuario pessoa) {
        return service.salvar(pessoa);
    }

    @PutMapping("/{id}")
    public Usuario atualizar(@PathVariable Long id, @RequestBody Usuario pessoa) {
        return service.atualizar(id, pessoa);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }




    @GetMapping("/nome")
    public List<Usuario> buscarPorNome(@RequestParam("valor") String nome) {
        return service.buscarPorNome(nome);
    }

    // Buscar pessoas por idade (ex: /pessoas/idade?valor=30)
    @GetMapping("/idade")
    public List<Usuario> buscarPorIdade(@RequestParam("valor") Integer idade) {
        return service.buscarPorIdade(idade);
    }

    // Paginação (ex: /pessoas/pagina?numero=0&tamanho=10)
    @GetMapping("/pagina")
    public Page<Usuario> listarPaginado(@RequestParam(defaultValue = "0") int numero,
                                       @RequestParam(defaultValue = "10") int tamanho) {
        return service.listarPaginado(numero, tamanho);
    }
}
