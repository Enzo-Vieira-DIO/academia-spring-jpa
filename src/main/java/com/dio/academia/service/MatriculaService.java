package com.dio.academia.service;

import com.dio.academia.model.Matricula;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MatriculaService {
    Matricula salvar(Matricula matricula);
    Matricula atualizar(Long id, Matricula matricula);
    void deletar(Long id);
    Matricula buscarPorId(Long id);
    List<Matricula> buscarTodos();
    Page<Matricula> buscarTodos(Pageable pageable);
    List<Matricula> buscarPorAluno(Long alunoId);
    List<Matricula> buscarPorStatus(String status);
    Optional<Matricula> buscarAtivaPorAluno(Long alunoId);
    long contarAtivas();
}