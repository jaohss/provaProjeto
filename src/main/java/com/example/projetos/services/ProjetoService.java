package com.example.projetos.services;

import com.example.projetos.dtos.InserirProjetoDTO;
import com.example.projetos.dtos.ProjetoDTO;
import com.example.projetos.models.Projeto;

public interface ProjetoService {
    Projeto adicionar(InserirProjetoDTO dto);
    ProjetoDTO buscarProjetoPorId(Integer id);
    Projeto vincularFuncionario(Integer id, InserirProjetoDTO dto);
    
}
