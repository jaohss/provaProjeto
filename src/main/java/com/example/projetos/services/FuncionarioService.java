package com.example.projetos.services;

import com.example.projetos.dtos.FuncionarioDTO;
import com.example.projetos.dtos.InserirFuncionarioDTO;
import com.example.projetos.models.Funcionario;

public interface FuncionarioService {
    Funcionario adicionar(InserirFuncionarioDTO dto);
    FuncionarioDTO buscarProjeto(Integer id);
    Funcionario atualizar(Integer id, InserirFuncionarioDTO dto);
    
}
