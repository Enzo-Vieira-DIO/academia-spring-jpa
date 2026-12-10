package com.dio.academia.controller;

import com.dio.academia.model.Matricula;
import com.dio.academia.service.MatriculaService;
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
@RequestMapping("/matriculas")
@Api(tags = "Matrículas", description = "Endpoints para gerenciamento de matrículas da academia")
public class MatriculaController {

    @Autowired
    private MatriculaService matriculaService;

    @PostMapping
    @ApiOperation("Cadastrar nova matrícula")
    public ResponseEntity<Matricula> criar(@Valid @RequestBody Matricula matricula) {
        Matricula salva = matriculaService.salvar(matricula);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @GetMapping
    @ApiOperation("Listar todas as matrículas (com paginação)")
    public ResponseEntity<Page<Matricula>> listar(
            @PageableDefault(size = 10, sort = "dataMatricula") Pageable pageable) {
        return ResponseEntity.ok(matriculaService.buscarTodos(pageable));
    }

    @GetMapping("/sem-paginacao")
    @ApiOperation("Listar todas as matrículas (sem paginação)")
    public ResponseEntity<List<Matricula>> listarTodas() {
        return ResponseEntity.ok(matriculaService.buscarTodos());
    }

    @GetMapping("/{id}")
    @ApiOperation("Buscar matrícula por ID")
    public ResponseEntity<Matricula> buscarPorId(
            @ApiParam(value = "ID da matrícula", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(matriculaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @ApiOperation("Atualizar matrícula")
    public ResponseEntity<Matricula> atualizar(
            @ApiParam(value = "ID da matrícula", required = true) @PathVariable Long id,
            @Valid @RequestBody Matricula matricula) {
        return ResponseEntity.ok(matriculaService.atualizar(id, matricula));
    }

    @DeleteMapping("/{id}")
    @ApiOperation("Deletar matrícula")
    public ResponseEntity<Void> deletar(
            @ApiParam(value = "ID da matrícula", required = true) @PathVariable Long id) {
        matriculaService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/aluno/{alunoId}")
    @ApiOperation("Listar matrículas de um aluno")
    public ResponseEntity<List<Matricula>> buscarPorAluno(
            @ApiParam(value = "ID do aluno", required = true) @PathVariable Long alunoId) {
        return ResponseEntity.ok(matriculaService.buscarPorAluno(alunoId));
    }

    @GetMapping("/status/{status}")
    @ApiOperation("Buscar matrículas por status (ATIVA, CANCELADA, EXPIRADA)")
    public ResponseEntity<List<Matricula>> buscarPorStatus(
            @ApiParam(value = "Status", required = true) @PathVariable String status) {
        return ResponseEntity.ok(matriculaService.buscarPorStatus(status));
    }

    @GetMapping("/aluno/{alunoId}/ativa")
    @ApiOperation("Buscar matrícula ativa de um aluno")
    public ResponseEntity<Optional<Matricula>> buscarAtivaPorAluno(
            @ApiParam(value = "ID do aluno", required = true) @PathVariable Long alunoId) {
        return ResponseEntity.ok(matriculaService.buscarAtivaPorAluno(alunoId));
    }

    @GetMapping("/estatisticas/ativas")
    @ApiOperation("Contar total de matrículas ativas")
    public ResponseEntity<Long> contarAtivas() {
        return ResponseEntity.ok(matriculaService.contarAtivas());
    }
}