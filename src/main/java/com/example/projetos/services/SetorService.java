package com.example.projetos.services;

import java.util.List;

import com.example.projetos.dtos.InserirSetorDTO;
import com.example.projetos.dtos.SetorDTO;
import com.example.projetos.models.Setor;

public interface SetorService {
    Setor adicionar(InserirSetorDTO dto);
    SetorDTO buscarSetorPorId(Integer id);

}
