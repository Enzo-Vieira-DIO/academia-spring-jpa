package com.dio.academia.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "tb_matriculas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id", nullable = false)
    @NotNull(message = "Aluno é obrigatório")
    private Aluno aluno;

    @Column(name = "plano", nullable = false, length = 50)
    @NotBlank(message = "Plano é obrigatório")
    @Size(max = 50, message = "Plano deve ter no máximo 50 caracteres")
    private String plano;

    @Column(name = "data_matricula", nullable = false)
    @NotNull(message = "Data de matrícula é obrigatória")
    @PastOrPresent(message = "Data de matrícula não pode ser futura")
    private LocalDate dataMatricula;

    @Column(name = "status", nullable = false, length = 20)
    @NotBlank(message = "Status é obrigatório")
    @Pattern(regexp = "^(ATIVA|CANCELADA|EXPIRADA)$", message = "Status deve ser: ATIVA, CANCELADA ou EXPIRADA")
    private String status = "ATIVA";

    @Column(name = "valor_mensalidade", precision = 10, scale = 2)
    @DecimalMin(value = "0.0", inclusive = false, message = "Valor deve ser maior que zero")
    private Double valorMensalidade;

    public boolean isAtiva() {
        return "ATIVA".equalsIgnoreCase(status);
    }
}