package com.example.projetos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.example.projetos.dtos.InserirProjetoDTO;
import com.example.projetos.dtos.ProjetoDTO;
import com.example.projetos.models.Projeto;
import com.example.projetos.services.ProjetoService;

public class ProjetoController {

    @Autowired
    private ProjetoService projetoService ;

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Projeto adicionar(@RequestBody InserirProjetoDTO projetoDTO) {
        return projetoService.adicionar(projetoDTO);
        
    }

    @GetMapping("/{id}")
    public ProjetoDTO obterPorId(@PathVariable Integer id){
        return projetoService.buscarProjetoPorId(id);
    }
    
}
