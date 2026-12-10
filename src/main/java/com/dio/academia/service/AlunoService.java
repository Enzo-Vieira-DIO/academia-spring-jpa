package com.dio.academia.service;

import com.dio.academia.model.Aluno;
import com.dio.academia.model.Endereco;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface AlunoService {

    Aluno salvar(Aluno aluno);
    Aluno atualizar(Long id, Aluno aluno);
    void deletar(Long id);
    Aluno buscarPorId(Long id);
    List<Aluno> buscarTodos();
    Page<Aluno> buscarTodos(Pageable pageable);

    // Buscas customizadas
    List<Aluno> buscarPorNome(String nome);
    List<Aluno> buscarPorBairro(String bairro);
    List<Aluno> buscarPorDataNascimento(LocalDate data);
    List<Aluno> buscarAniversariantesDoMes();

    // Projeções
    List<AlunoResumo> buscarResumoPorBairro(String bairro);
    List<AlunoComIdadeView> buscarTodosComIdade();
}

interface AlunoResumo {
    Long getId();
    String getNome();
    String getCpf();
}

interface AlunoComIdadeView {
    Long getId();
    String getNome();
    String getCpf();
    Integer getIdade();
}