package com.example.projetos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.example.projetos.dtos.FuncionarioDTO;
import com.example.projetos.dtos.InserirFuncionarioDTO;

import com.example.projetos.models.Funcionario;

import com.example.projetos.services.FuncionarioService;


public class FuncionarioController {

    @Autowired
    private FuncionarioService funcionarioService ;

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Funcionario adicionar(@RequestBody InserirFuncionarioDTO funcionarioDTO) {
        return funcionarioService.adicionar(funcionarioDTO);
        
    }

    @GetMapping("/{id}/projetos")
    public FuncionarioDTO buscarProjetos(@PathVariable Integer id) {
        return funcionarioService.buscarProjeto(id);
    }
    
}
