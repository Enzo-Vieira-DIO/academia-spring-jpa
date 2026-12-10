package com.dio.academia.service;

import com.dio.academia.model.Matricula;
import com.dio.academia.model.Aluno;
import com.dio.academia.repository.MatriculaRepository;
import com.dio.academia.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MatriculaServiceImpl implements MatriculaService {

    @Autowired
    private MatriculaRepository matriculaRepository;

    @Autowired
    private AlunoRepository alunoRepository;

    @Override
    public Matricula salvar(Matricula matricula) {
        Aluno aluno = alunoRepository.findById(matricula.getAluno().getId())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
        matricula.setAluno(aluno);
        return matriculaRepository.save(matricula);
    }

    @Override
    public Matricula atualizar(Long id, Matricula matricula) {
        Matricula existente = buscarPorId(id);
        existente.setPlano(matricula.getPlano());
        existente.setStatus(matricula.getStatus());
        existente.setValorMensalidade(matricula.getValorMensalidade());
        return matriculaRepository.save(existente);
    }

    @Override
    public void deletar(Long id) {
        if (!matriculaRepository.existsById(id)) {
            throw new RuntimeException("Matrícula não encontrada com id: " + id);
        }
        matriculaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Matricula buscarPorId(Long id) {
        return matriculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matrícula não encontrada com id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Matricula> buscarTodos() {
        return matriculaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Matricula> buscarTodos(Pageable pageable) {
        return matriculaRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Matricula> buscarPorAluno(Long alunoId) {
        return matriculaRepository.findByAlunoId(alunoId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Matricula> buscarPorStatus(String status) {
        return matriculaRepository.findByStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Matricula> buscarAtivaPorAluno(Long alunoId) {
        return matriculaRepository.findAtivaByAlunoId(alunoId);
    }

    @Override
    @Transactional(readOnly = true)
    public long contarAtivas() {
        return matriculaRepository.countAtivas();
    }
}