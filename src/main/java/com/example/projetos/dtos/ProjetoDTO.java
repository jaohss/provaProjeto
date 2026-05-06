package com.example.projetos.dtos;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjetoDTO {
    private Integer id;
    private String nome;
    private String descricao;
    private LocalDate dataInicio, dataFim;
    private FuncionarioDTO funcionario;
    private List<FuncionarioDTO> funcionarios;
    
    
}
