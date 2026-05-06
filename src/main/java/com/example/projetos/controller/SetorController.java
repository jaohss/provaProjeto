package com.example.projetos.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.projetos.dtos.InserirSetorDTO;
import com.example.projetos.dtos.SetorDTO;
import com.example.projetos.models.Setor;
import com.example.projetos.services.SetorService;



@RestController
@RequestMapping("/setor")
public class SetorController {

    @Autowired
    private SetorService setorService;

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Setor adicionar(@RequestBody InserirSetorDTO setorDTO) {
        return setorService.adicionar(setorDTO);
        
    }

    @GetMapping("/{id}")
    public SetorDTO obterPorId(@PathVariable Integer id){
        return setorService.buscarSetorPorId(id);
    }
    

    
}
