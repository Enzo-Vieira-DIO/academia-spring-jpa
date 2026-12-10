package com.dio.academia.repository;

import com.dio.academia.model.Aluno;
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
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    // Query Methods (Derived Queries)
    List<Aluno> findByNomeContainingIgnoreCase(String nome);
    List<Aluno> findByDataNascimento(LocalDate dataNascimento);
    List<Aluno> findByDataNascimentoBetween(LocalDate inicio, LocalDate fim);
    List<Aluno> findByEnderecoBairroIgnoreCase(String bairro);
    List<Aluno> findByEnderecoCidadeIgnoreCase(String cidade);
    List<Aluno> findByEnderecoUfIgnoreCase(String uf);
    List<Aluno> findByCpf(String cpf);
    List<Aluno> findByNomeStartingWithIgnoreCase(String prefixo);
    List<Aluno> findByNomeEndingWithIgnoreCase(String sufixo);

    // Com ordenação
    List<Aluno> findByEnderecoBairroIgnoreCaseOrderByNomeAsc(String bairro);
    List<Aluno> findByDataNascimentoOrderByNomeAsc(LocalDate dataNascimento);

    // Com paginação
    Page<Aluno> findByEnderecoBairroIgnoreCase(String bairro, Pageable pageable);
    Page<Aluno> findByNomeContainingIgnoreCase(String nome, Pageable pageable);

    // Navegação via relacionamentos (Joins automáticos)
    List<Aluno> findByAvaliacoesFisicasDataAvaliacao(LocalDate data);
    List<Aluno> findByMatriculasStatus(String status);
    List<Aluno> findByMatriculasPlanoIgnoreCase(String plano);

    // @Query JPQL - Aniversariantes do mês (PostgreSQL)
    @Query(value = "SELECT a FROM Aluno a WHERE EXTRACT(MONTH FROM a.dataNascimento) = :mes")
    List<Aluno> findAniversariantesDoMes(@Param("mes") Integer mes);

    // @Query JPQL - Com JOIN FETCH (evita N+1)
    @Query("SELECT a FROM Aluno a LEFT JOIN FETCH a.avaliacoesFisicas WHERE a.id = :id")
    Optional<Aluno> findWithAvaliacoes(@Param("id") Long id);

    @Query("SELECT a FROM Aluno a LEFT JOIN FETCH a.matriculas WHERE a.id = :id")
    Optional<Aluno> findWithMatriculas(@Param("id") Long id);

    // Projeção - Interface
    List<AlunoResumo> findByEnderecoBairroIgnoreCase(String bairro);

    // Projeção - Class-based (DTO)
    @Query("SELECT new com.dio.academia.view.AlunoComIdadeView(a.id, a.nome, a.cpf, a.dataNascimento) FROM Aluno a")
    List<AlunoComIdadeView> findAllComIdade();

    // UPDATE/DELETE
    @Query("UPDATE Aluno a SET a.endereco.bairro = :bairro WHERE a.id = :id")
    int updateBairro(@Param("id") Long id, @Param("bairro") String bairro);
}