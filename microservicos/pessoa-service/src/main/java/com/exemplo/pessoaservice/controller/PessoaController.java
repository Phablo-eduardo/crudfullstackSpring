package com.exemplo.pessoaservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exemplo.pessoaservice.model.Pessoa;
import com.exemplo.pessoaservice.service.PessoaService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/pessoas")
@CrossOrigin("*")
public class PessoaController {
    @Autowired
    private PessoaService service;

    @GetMapping
    public List<Pessoa> listarPessoa() {
        return service.listarTodasPessoas();
    }
    
    @PostMapping("/add")
    public Pessoa criarPessoa(@RequestBody Pessoa p) {
        return service.salvarPessoa(p);
    }

    @PutMapping("/alter/{id}")
    public Pessoa alterarPessoa(@PathVariable long id, @RequestBody Pessoa p) {
        return service.atualizarPessoa(id, p);
    }

    @DeleteMapping("/delete/{id}")
    public void deletePessoaById(@PathVariable long id) {
        service.excluirPessoa(id);
    }
    

}
