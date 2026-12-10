package com.dio.academia.repository;

import com.dio.academia.model.Matricula;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    List<Matricula> findByAlunoId(Long alunoId);
    List<Matricula> findByStatus(String status);
    List<Matricula> findByPlanoIgnoreCase(String plano);
    List<Matricula> findByDataMatriculaBetween(LocalDate inicio, LocalDate fim);

    Page<Matricula> findByAlunoId(Long alunoId, Pageable pageable);
    Page<Matricula> findByStatus(String status, Pageable pageable);

    // Navegação via relacionamento (Join automático)
    List<Matricula> findByAlunoEnderecoBairroIgnoreCase(String bairro);
    List<Matricula> findByAlunoEnderecoCidadeIgnoreCase(String cidade);
    List<Matricula> findByAlunoNomeContainingIgnoreCase(String nome);

    @Query("SELECT m FROM Matricula m WHERE m.aluno.id = :alunoId AND m.status = 'ATIVA' ORDER BY m.dataMatricula DESC")
    Optional<Matricula> findAtivaByAlunoId(@Param("alunoId") Long alunoId);

    @Query("SELECT COUNT(m) FROM Matricula m WHERE m.status = 'ATIVA'")
    long countAtivas();
}