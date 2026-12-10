package com.dio.academia.service;

import com.dio.academia.client.ViaCepClient;
import com.dio.academia.model.Aluno;
import com.dio.academia.model.Endereco;
import com.dio.academia.repository.AlunoRepository;
import com.dio.academia.repository.EnderecoRepository;
import com.dio.academia.view.AlunoComIdadeView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AlunoServiceImpl implements AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private ViaCepClient viaCepClient;

    @Override
    public Aluno salvar(Aluno aluno) {
        if (aluno.getEndereco() != null && aluno.getEndereco().getCep() != null) {
            aluno.setEndereco(buscarOuCriarEndereco(aluno.getEndereco().getCep()));
        }
        return alunoRepository.save(aluno);
    }

    @Override
    public Aluno atualizar(Long id, Aluno aluno) {
        Aluno existente = buscarPorId(id);
        existente.setNome(aluno.getNome());
        existente.setCpf(aluno.getCpf());
        existente.setDataNascimento(aluno.getDataNascimento());
        existente.setTelefone(aluno.getTelefone());
        existente.setEmail(aluno.getEmail());

        if (aluno.getEndereco() != null && aluno.getEndereco().getCep() != null) {
            existente.setEndereco(buscarOuCriarEndereco(aluno.getEndereco().getCep()));
        }
        return alunoRepository.save(existente);
    }

    @Override
    public void deletar(Long id) {
        if (!alunoRepository.existsById(id)) {
            throw new RuntimeException("Aluno não encontrado com id: " + id);
        }
        alunoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Aluno buscarPorId(Long id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Aluno> buscarTodos() {
        return alunoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Aluno> buscarTodos(Pageable pageable) {
        return alunoRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Aluno> buscarPorNome(String nome) {
        return alunoRepository.findByNomeContainingIgnoreCase(nome);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Aluno> buscarPorBairro(String bairro) {
        return alunoRepository.findByEnderecoBairroIgnoreCase(bairro);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Aluno> buscarPorDataNascimento(LocalDate data) {
        return alunoRepository.findByDataNascimento(data);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Aluno> buscarAniversariantesDoMes() {
        int mesAtual = LocalDate.now().getMonthValue();
        return alunoRepository.findAniversariantesDoMes(mesAtual);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlunoResumo> buscarResumoPorBairro(String bairro) {
        return alunoRepository.findByEnderecoBairroIgnoreCase(bairro);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlunoComIdadeView> buscarTodosComIdade() {
        return alunoRepository.findAllComIdade();
    }

    // Facade - Strategy Pattern (ViaCepClient como Strategy)
    private Endereco buscarOuCriarEndereco(String cep) {
        String cepLimpo = cep.replaceAll("[^0-9]", "");
        Optional<Endereco> existente = enderecoRepository.findById(cepLimpo);

        if (existente.isPresent()) {
            return existente.get();
        }

        // Chama ViaCEP (Strategy)
        Endereco viaCep = viaCepClient.buscarPorCep(cepLimpo);
        if (viaCep != null && viaCep.getCep() != null && !viaCep.getCep().contains("erro")) {
            return enderecoRepository.save(viaCep);
        }

        throw new RuntimeException("CEP não encontrado: " + cep);
    }
}