package com.example.projetos.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.projetos.dtos.InserirSetorDTO;
import com.example.projetos.dtos.SetorDTO;
import com.example.projetos.models.Setor;
import com.example.projetos.repositories.SetorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SetorServiceImpl implements SetorService {

    @Autowired
    private SetorRepository setorRepository;

    @Override
    public Setor adicionar(InserirSetorDTO dto) {
        Setor setor = Setor.builder()
                .nome(dto.getNome())
                .build();
        return setorRepository.save(setor);
    }

    @Override
    public SetorDTO buscarSetorPorId(Integer id) {
        Setor setor = setorRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Setor não encontrado"));

        return SetorDTO.builder()
                .id(setor.getId())
                .nome(setor.getNome())
                .build();
    }


}
