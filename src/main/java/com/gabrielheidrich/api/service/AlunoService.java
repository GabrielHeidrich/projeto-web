package com.gabrielheidrich.api.service;

import com.gabrielheidrich.api.entity.AlunoEntity;
import com.gabrielheidrich.api.repository.AlunoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AlunoService {
    private final AlunoRepository alunoRepository;
    public AlunoService(AlunoRepository alunoRepository) { this.alunoRepository = alunoRepository; }

    @Transactional(readOnly = true)
    public AlunoEntity buscarPorId(Long idAluno) {
        return alunoRepository.findById(idAluno)
            .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado"));
    }

    @Transactional(readOnly = true)
    public List<AlunoEntity> buscarPorNome(String nome) {
        return alunoRepository.findByNomeContainingIgnoreCase(nome);
    }
}
