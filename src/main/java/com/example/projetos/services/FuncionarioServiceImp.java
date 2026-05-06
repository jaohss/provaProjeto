package com.example.projetos.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.projetos.dtos.FuncionarioDTO;
import com.example.projetos.dtos.InserirFuncionarioDTO;
import com.example.projetos.dtos.SetorDTO;
import com.example.projetos.models.Funcionario;
import com.example.projetos.models.Setor;
import com.example.projetos.repositories.FuncionarioRepository;
import com.example.projetos.repositories.SetorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioServiceImp implements FuncionarioService {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private SetorRepository setorRepository;

    @Override
    public Funcionario adicionar(InserirFuncionarioDTO dto) {
        Setor setor = setorRepository.findById(dto.getSetorId())
                .orElseThrow(() -> new RegraNegocioException("Setor não encontrado"));

        Funcionario funcionario = Funcionario.builder()
                .nome(dto.getNome())
                .setor(setor)
                .build();

        return funcionarioRepository.save(funcionario);
    }

    @Override
    public FuncionarioDTO buscarProjeto(Integer id) {
        Funcionario funcionario = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Funcionário não encontrado"));

        return FuncionarioDTO.builder()
                .id(funcionario.getId())
                .nome(funcionario.getNome())
                .setor(
                    SetorDTO.builder()
                        .id(funcionario.getSetor().getId())
                        .nome(funcionario.getSetor().getNome())
                        .build()
                )
                .build();
    }

    @Override
    public Funcionario atualizar(Integer id, InserirFuncionarioDTO dto) {
        Funcionario funcionario = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Funcionário não encontrado"));

        Setor setor = setorRepository.findById(dto.getSetorId())
                .orElseThrow(() -> new RegraNegocioException("Setor não encontrado"));

        funcionario.setNome(dto.getNome());
        funcionario.setSetor(setor);
        return funcionarioRepository.save(funcionario);
    }


}
