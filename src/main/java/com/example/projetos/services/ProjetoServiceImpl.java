package com.example.projetos.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.projetos.dtos.FuncionarioDTO;
import com.example.projetos.dtos.InserirProjetoDTO;
import com.example.projetos.dtos.ProjetoDTO;
import com.example.projetos.models.Funcionario;
import com.example.projetos.models.Projeto;
import com.example.projetos.repositories.FuncionarioRepository;
import com.example.projetos.repositories.ProjetoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjetoServiceImpl implements ProjetoService {

    @Autowired
    private ProjetoRepository projetoRepository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Override
    public Projeto adicionar(InserirProjetoDTO dto) {
        if (dto.getDataFim().isBefore(dto.getDataInicio())) {
            throw new RegraNegocioException("A data fim não pode ser anterior à data início");
        }

        Projeto projeto = Projeto.builder()
                .descricao(dto.getDescricao())
                .dataInicio(dto.getDataInicio())
                .dataFim(dto.getDataFim())
                .funcionarios(new ArrayList<>()) 
                .build();

        return projetoRepository.save(projeto);
    }


    @Override
public ProjetoDTO buscarProjetoPorId(Integer id) {
    Projeto projeto = projetoRepository.findById(id)
            .orElseThrow(() -> new RegraNegocioException("Projeto não encontrado"));

    List<FuncionarioDTO> funcionariosDTO = projeto.getFuncionarios().stream()
            .map(f -> FuncionarioDTO.builder()
                    .id(f.getId())
                    .nome(f.getNome())
                    .build())
            .toList();

    return ProjetoDTO.builder()
            .id(projeto.getId())
            .descricao(projeto.getDescricao())
            .dataInicio(projeto.getDataInicio())
            .dataFim(projeto.getDataFim())
            .funcionarios(funcionariosDTO) 
            .build();
}

    @Override
    public Projeto vincularFuncionario(Integer id, InserirProjetoDTO dto) {
        Projeto projeto = projetoRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Projeto não encontrado"));

        Funcionario funcionario = funcionarioRepository.findById(dto.getFuncionarioId())
                .orElseThrow(() -> new RegraNegocioException("Funcionário não encontrado"));

        if (projeto.getFuncionarios().contains(funcionario)) {
            throw new RegraNegocioException("Funcionário já vinculado a este projeto");
        }

        projeto.getFuncionarios().add(funcionario);

        return projetoRepository.save(projeto);
    }

}
