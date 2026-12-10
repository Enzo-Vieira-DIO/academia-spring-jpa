package com.dio.academia.repository;

import com.dio.academia.model.AvaliacaoFisica;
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
public interface AvaliacaoFisicaRepository extends JpaRepository<AvaliacaoFisica, Long> {

    List<AvaliacaoFisica> findByAlunoId(Long alunoId);
    List<AvaliacaoFisica> findByAlunoIdOrderByDataAvaliacaoDesc(Long alunoId);
    List<AvaliacaoFisica> findByDataAvaliacao(LocalDate data);
    List<AvaliacaoFisica> findByDataAvaliacaoBetween(LocalDate inicio, LocalDate fim);

    Page<AvaliacaoFisica> findByAlunoId(Long alunoId, Pageable pageable);

    @Query("SELECT a FROM AvaliacaoFisica a WHERE a.aluno.id = :alunoId ORDER BY a.dataAvaliacao DESC")
    Optional<AvaliacaoFisica> findLatestByAlunoId(@Param("alunoId") Long alunoId);

    @Query("SELECT a FROM AvaliacaoFisica a WHERE a.aluno.id = :alunoId AND a.dataAvaliacao = (SELECT MAX(a2.dataAvaliacao) FROM AvaliacaoFisica a2 WHERE a2.aluno.id = :alunoId)")
    Optional<AvaliacaoFisica> findUltimaAvaliacao(@Param("alunoId") Long alunoId);
}