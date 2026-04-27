package com.exemplo.crudmongo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exemplo.crudmongo.Model.Pessoa;
import com.exemplo.crudmongo.Model.Professor;
import com.exemplo.crudmongo.service.ProfessorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/professores")
@CrossOrigin(origins = "*")
public class ProfessorController {

    @Autowired
    private final ProfessorService service;

    public ProfessorController(ProfessorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Professor> listar() {
        return service.listarTodas();
    }

    // Buscar pessoas por nome (ex: /pessoas/nome?valor=joao)
    @GetMapping("/nome")
    public List<Professor> buscarPorNome(@RequestParam("valor") String nome) {
        return service.buscarporNome(nome);
    }

    // Buscar pessoas por idade (ex: /pessoas/idade?valor=30)
    @GetMapping("/idade")
    public List<Professor> buscarPorIdade(@RequestParam("valor") Integer idade) {
        return service.buscarporIdade(idade);
    }

    // Paginação (ex: /pessoas/pagina?numero=0&tamanho=10)
    @GetMapping("/pagina")
    public Page<Professor> listarPaginado(@RequestParam(defaultValue = "0") int numero,
            @RequestParam(defaultValue = "10") int tamanho) {
        return service.listarPaginado(numero, tamanho);
    }

    /**
     * Cria uma nova pessoa.
     * Método acessível via POST em /pessoas
     * 
     * @param pessoa Objeto Pessoa recebido no corpo da requisição
     * @return Pessoa criada
     */
    @PostMapping
    public Pessoa criar(@RequestBody Pessoa pessoa) {
        return service.salvar(pessoa);
    }

    /**
     * Atualiza uma pessoa existente pelo ID.
     * Método acessível via PUT em /pessoas/{id}
     * 
     * @param id     Identificador da pessoa a ser atualizada
     * @param pessoa Dados atualizados da pessoa
     * @return Pessoa atualizada
     */
    @PutMapping("/{id}")
    public Pessoa atualizar(@PathVariable Long id,
            @RequestBody Pessoa pessoa) {
        return service.atualizar(id, pessoa);
    }

    /**
     * Exclui uma pessoa pelo ID.
     * Método acessível via DELETE em /pessoas/{id}
     * 
     * @param id Identificador da pessoa a ser excluída
     */
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

}