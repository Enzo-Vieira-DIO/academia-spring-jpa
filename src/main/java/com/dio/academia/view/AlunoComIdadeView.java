package com.dio.academia.view;

import lombok.AllArgsConstructor;
import lombok.Value;

import java.time.LocalDate;
import java.time.Period;

@Value
@AllArgsConstructor
public class AlunoComIdadeView {
    Long id;
    String nome;
    String cpf;
    Integer idade;

    public AlunoComIdadeView(Long id, String nome, String cpf, LocalDate dataNascimento) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.idade = Period.between(dataNascimento, LocalDate.now()).getYears();
    }
}