package com.dio.academia.controller;

import com.dio.academia.model.AvaliacaoFisica;
import com.dio.academia.service.AvaliacaoFisicaService;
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
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/avaliacoes")
@Api(tags = "Avaliações Físicas", description = "Endpoints para gerenciamento de avaliações físicas dos alunos")
public class AvaliacaoFisicaController {

    @Autowired
    private AvaliacaoFisicaService avaliacaoService;

    @PostMapping
    @ApiOperation("Cadastrar nova avaliação física")
    public ResponseEntity<AvaliacaoFisica> criar(@Valid @RequestBody AvaliacaoFisica avaliacao) {
        AvaliacaoFisica salva = avaliacaoService.salvar(avaliacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @GetMapping
    @ApiOperation("Listar todas as avaliações (com paginação)")
    public ResponseEntity<Page<AvaliacaoFisica>> listar(
            @PageableDefault(size = 10, sort = "dataAvaliacao") Pageable pageable) {
        return ResponseEntity.ok(avaliacaoService.buscarTodos(pageable));
    }

    @GetMapping("/sem-paginacao")
    @ApiOperation("Listar todas as avaliações (sem paginação)")
    public ResponseEntity<List<AvaliacaoFisica>> listarTodas() {
        return ResponseEntity.ok(avaliacaoService.buscarTodos());
    }

    @GetMapping("/{id}")
    @ApiOperation("Buscar avaliação por ID")
    public ResponseEntity<AvaliacaoFisica> buscarPorId(
            @ApiParam(value = "ID da avaliação", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(avaliacaoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @ApiOperation("Atualizar avaliação")
    public ResponseEntity<AvaliacaoFisica> atualizar(
            @ApiParam(value = "ID da avaliação", required = true) @PathVariable Long id,
            @Valid @RequestBody AvaliacaoFisica avaliacao) {
        return ResponseEntity.ok(avaliacaoService.atualizar(id, avaliacao));
    }

    @DeleteMapping("/{id}")
    @ApiOperation("Deletar avaliação")
    public ResponseEntity<Void> deletar(
            @ApiParam(value = "ID da avaliação", required = true) @PathVariable Long id) {
        avaliacaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/aluno/{alunoId}")
    @ApiOperation("Listar avaliações de um aluno (mais recentes primeiro)")
    public ResponseEntity<List<AvaliacaoFisica>> buscarPorAluno(
            @ApiParam(value = "ID do aluno", required = true) @PathVariable Long alunoId) {
        return ResponseEntity.ok(avaliacaoService.buscarPorAluno(alunoId));
    }

    @GetMapping("/aluno/{alunoId}/ultima")
    @ApiOperation("Buscar última avaliação de um aluno")
    public ResponseEntity<Optional<AvaliacaoFisica>> buscarUltimaPorAluno(
            @ApiParam(value = "ID do aluno", required = true) @PathVariable Long alunoId) {
        return ResponseEntity.ok(avaliacaoService.buscarUltimaPorAluno(alunoId));
    }
}