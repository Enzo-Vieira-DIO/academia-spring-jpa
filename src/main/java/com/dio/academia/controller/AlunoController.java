package com.dio.academia.controller;

import com.dio.academia.model.Aluno;
import com.dio.academia.service.AlunoService;
import com.dio.academia.view.AlunoComIdadeView;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/alunos")
@Api(tags = "Alunos", description = "Endpoints para gerenciamento de alunos da academia")
public class AlunoController {

    @Autowired
    private AlunoService alunoService;

    @PostMapping
    @ApiOperation("Cadastrar novo aluno")
    public ResponseEntity<Aluno> criar(@Valid @RequestBody Aluno aluno) {
        Aluno salvo = alunoService.salvar(aluno);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    @ApiOperation("Listar todos os alunos (com paginação)")
    public ResponseEntity<Page<Aluno>> listar(
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {
        return ResponseEntity.ok(alunoService.buscarTodos(pageable));
    }

    @GetMapping("/sem-paginacao")
    @ApiOperation("Listar todos os alunos (sem paginação)")
    public ResponseEntity<List<Aluno>> listarTodos() {
        return ResponseEntity.ok(alunoService.buscarTodos());
    }

    @GetMapping("/{id}")
    @ApiOperation("Buscar aluno por ID")
    public ResponseEntity<Aluno> buscarPorId(
            @ApiParam(value = "ID do aluno", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(alunoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @ApiOperation("Atualizar aluno")
    public ResponseEntity<Aluno> atualizar(
            @ApiParam(value = "ID do aluno", required = true) @PathVariable Long id,
            @Valid @RequestBody Aluno aluno) {
        return ResponseEntity.ok(alunoService.atualizar(id, aluno));
    }

    @DeleteMapping("/{id}")
    @ApiOperation("Deletar aluno")
    public ResponseEntity<Void> deletar(
            @ApiParam(value = "ID do aluno", required = true) @PathVariable Long id) {
        alunoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/nome")
    @ApiOperation("Buscar alunos por nome (contém)")
    public ResponseEntity<List<Aluno>> buscarPorNome(
            @RequestParam @ApiParam("Parte do nome") String nome) {
        return ResponseEntity.ok(alunoService.buscarPorNome(nome));
    }

    @GetMapping("/buscar/bairro")
    @ApiOperation("Buscar alunos por bairro")
    public ResponseEntity<List<Aluno>> buscarPorBairro(
            @RequestParam @ApiParam("Bairro") String bairro) {
        return ResponseEntity.ok(alunoService.buscarPorBairro(bairro));
    }

    @GetMapping("/buscar/data-nascimento")
    @ApiOperation("Buscar alunos por data de nascimento")
    public ResponseEntity<List<Aluno>> buscarPorDataNascimento(
            @RequestParam @ApiParam("Data (yyyy-MM-dd)") LocalDate data) {
        return ResponseEntity.ok(alunoService.buscarPorDataNascimento(data));
    }

    @GetMapping("/aniversariantes")
    @ApiOperation("Listar aniversariantes do mês atual")
    public ResponseEntity<List<Aluno>> aniversariantesDoMes() {
        return ResponseEntity.ok(alunoService.buscarAniversariantesDoMes());
    }

    @GetMapping("/projecao/resumo-por-bairro")
    @ApiOperation("Projeção: Resumo de alunos por bairro (apenas id, nome, cpf)")
    public ResponseEntity<List<AlunoService.AlunoResumo>> resumoPorBairro(
            @RequestParam @ApiParam("Bairro") String bairro) {
        return ResponseEntity.ok(alunoService.buscarResumoPorBairro(bairro));
    }

    @GetMapping("/projecao/com-idade")
    @ApiOperation("Projeção: Todos alunos com idade calculada")
    public ResponseEntity<List<AlunoComIdadeView>> todosComIdade() {
        return ResponseEntity.ok(alunoService.buscarTodosComIdade());
    }
}