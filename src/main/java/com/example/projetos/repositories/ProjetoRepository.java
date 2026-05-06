package com.example.projetos.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.projetos.models.Projeto;

public interface ProjetoRepository extends  JpaRepository<Projeto, Integer> {

    @Query("select p from Projeto p left join fetch p.funcionarios f where p.id = :id")
    Projeto findProjetoByFuncionario (@Param("id") Long id);

    List<Projeto> findByDateBetween(LocalDate dataInicio, LocalDate dataFim);

}
