package com.dio.academia.service;

import com.dio.academia.model.AvaliacaoFisica;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AvaliacaoFisicaService {
    AvaliacaoFisica salvar(AvaliacaoFisica avaliacao);
    AvaliacaoFisica atualizar(Long id, AvaliacaoFisica avaliacao);
    void deletar(Long id);
    AvaliacaoFisica buscarPorId(Long id);
    List<AvaliacaoFisica> buscarTodos();
    Page<AvaliacaoFisica> buscarTodos(Pageable pageable);
    List<AvaliacaoFisica> buscarPorAluno(Long alunoId);
    Optional<AvaliacaoFisica> buscarUltimaPorAluno(Long alunoId);
}