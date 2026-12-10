package com.dio.academia.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Entity
@Table(name = "tb_enderecos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Endereco {

    @Id
    @Column(name = "cep", length = 8)
    @NotBlank(message = "CEP é obrigatório")
    @Size(min = 8, max = 8, message = "CEP deve ter 8 dígitos")
    private String cep;

    @Column(name = "logradouro", nullable = false)
    @NotBlank(message = "Logradouro é obrigatório")
    private String logradouro;

    @Column(name = "bairro", nullable = false)
    @NotBlank(message = "Bairro é obrigatório")
    private String bairro;

    @Column(name = "cidade", nullable = false)
    @NotBlank(message = "Cidade é obrigatória")
    private String cidade;

    @Column(name = "uf", length = 2, nullable = false)
    @NotBlank(message = "UF é obrigatória")
    @Size(min = 2, max = 2, message = "UF deve ter 2 caracteres")
    private String uf;

    @Column(name = "complemento")
    private String complemento;
}