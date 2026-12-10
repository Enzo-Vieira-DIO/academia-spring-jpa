package com.dio.academia.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "tb_avaliacoes_fisicas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AvaliacaoFisica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id", nullable = false)
    @NotNull(message = "Aluno é obrigatório")
    private Aluno aluno;

    @Column(name = "data_avaliacao", nullable = false)
    @NotNull(message = "Data da avaliação é obrigatória")
    @PastOrPresent(message = "Data da avaliação não pode ser futura")
    private LocalDate dataAvaliacao;

    @Column(name = "peso", nullable = false, precision = 5, scale = 2)
    @NotNull(message = "Peso é obrigatório")
    @DecimalMin(value = "0.0", inclusive = false, message = "Peso deve ser maior que zero")
    @Digits(integer = 3, fraction = 2, message = "Peso inválido (ex: 70.50)")
    private Double peso;

    @Column(name = "altura", nullable = false, precision = 3, scale = 2)
    @NotNull(message = "Altura é obrigatória")
    @DecimalMin(value = "0.0", inclusive = false, message = "Altura deve ser maior que zero")
    @Digits(integer = 1, fraction = 2, message = "Altura inválida (ex: 1.75)")
    private Double altura;

    @Column(name = "imc", precision = 4, scale = 2)
    private Double imc;

    @PrePersist
    @PreUpdate
    public void calcularImc() {
        if (peso != null && altura != null && altura > 0) {
            this.imc = Math.round((peso / (altura * altura)) * 100.0) / 100.0;
        }
    }

    public String getClassificacaoImc() {
        if (imc == null) return "N/A";
        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 25) return "Peso normal";
        if (imc < 30) return "Sobrepeso";
        if (imc < 35) return "Obesidade grau I";
        if (imc < 40) return "Obesidade grau II";
        return "Obesidade grau III";
    }
}