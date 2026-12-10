package com.dio.academia.service;

import com.dio.academia.model.AvaliacaoFisica;
import com.dio.academia.model.Aluno;
import com.dio.academia.repository.AvaliacaoFisicaRepository;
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
public class AvaliacaoFisicaServiceImpl implements AvaliacaoFisicaService {

    @Autowired
    private AvaliacaoFisicaRepository avaliacaoRepository;

    @Autowired
    private AlunoRepository alunoRepository;

    @Override
    public AvaliacaoFisica salvar(AvaliacaoFisica avaliacao) {
        Aluno aluno = alunoRepository.findById(avaliacao.getAluno().getId())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
        avaliacao.setAluno(aluno);
        return avaliacaoRepository.save(avaliacao);
    }

    @Override
    public AvaliacaoFisica atualizar(Long id, AvaliacaoFisica avaliacao) {
        AvaliacaoFisica existente = buscarPorId(id);
        existente.setDataAvaliacao(avaliacao.getDataAvaliacao());
        existente.setPeso(avaliacao.getPeso());
        existente.setAltura(avaliacao.getAltura());
        return avaliacaoRepository.save(existente);
    }

    @Override
    public void deletar(Long id) {
        if (!avaliacaoRepository.existsById(id)) {
            throw new RuntimeException("Avaliação não encontrada com id: " + id);
        }
        avaliacaoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public AvaliacaoFisica buscarPorId(Long id) {
        return avaliacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avaliação não encontrada com id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AvaliacaoFisica> buscarTodos() {
        return avaliacaoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AvaliacaoFisica> buscarTodos(Pageable pageable) {
        return avaliacaoRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AvaliacaoFisica> buscarPorAluno(Long alunoId) {
        return avaliacaoRepository.findByAlunoIdOrderByDataAvaliacaoDesc(alunoId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AvaliacaoFisica> buscarUltimaPorAluno(Long alunoId) {
        return avaliacaoRepository.findUltimaAvaliacao(alunoId);
    }
}