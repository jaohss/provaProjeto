package com.example.projetos.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InserirFuncionarioDTO {
    private Integer id;
    private String nome;
    private Integer setorId;

    
}
