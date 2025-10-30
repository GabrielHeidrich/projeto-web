package com.gabrielheidrich.api.service;

import com.gabrielheidrich.api.dto.AlunoRequestDTO;
import com.gabrielheidrich.api.dto.TurmaRequestDTO;
import com.gabrielheidrich.api.entity.AlunoEntity;
import com.gabrielheidrich.api.entity.TurmaEntity;
import com.gabrielheidrich.api.repository.AlunoRepository;
import com.gabrielheidrich.api.repository.TurmaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TurmaService {
    private final TurmaRepository turmaRepository;
    private final AlunoRepository alunoRepository;

    public TurmaService(TurmaRepository turmaRepository, AlunoRepository alunoRepository) {
        this.turmaRepository = turmaRepository;
        this.alunoRepository = alunoRepository;
    }

    @Transactional
    public TurmaEntity criarTurmaComAlunos(TurmaRequestDTO dto) {
        TurmaEntity turma = new TurmaEntity();
        turma.setNome(dto.getNome());
        turma.setCurso(dto.getCurso());
        turma.setPeriodo(dto.getPeriodo());
        if (dto.getAlunos() != null) {
            for (AlunoRequestDTO a : dto.getAlunos()) {
                AlunoEntity aluno = new AlunoEntity();
                aluno.setNome(a.getNome());
                turma.addAluno(aluno);
            }
        }
        return turmaRepository.save(turma);
    }

    @Transactional
    public List<AlunoEntity> adicionarVariosAlunos(Long idTurma, List<AlunoRequestDTO> alunosDTO) {
        TurmaEntity turma = turmaRepository.findById(idTurma)
            .orElseThrow(() -> new EntityNotFoundException("Turma não encontrada"));
        for (AlunoRequestDTO dto : alunosDTO) {
            AlunoEntity aluno = new AlunoEntity();
            aluno.setNome(dto.getNome());
            aluno.setTurma(turma);
            alunoRepository.save(aluno);
        }
        return alunoRepository.findAll().stream().filter(a -> a.getTurma().getId().equals(idTurma)).toList();
    }

    @Transactional
    public AlunoEntity adicionarUmAluno(Long idTurma, AlunoRequestDTO alunoDTO) {
        TurmaEntity turma = turmaRepository.findById(idTurma)
            .orElseThrow(() -> new EntityNotFoundException("Turma não encontrada"));
        AlunoEntity aluno = new AlunoEntity();
        aluno.setNome(alunoDTO.getNome());
        aluno.setTurma(turma);
        return alunoRepository.save(aluno);
    }

    @Transactional(readOnly = true)
    public List<AlunoEntity> listarAlunosDaTurma(Long idTurma) {
        TurmaEntity turma = turmaRepository.findById(idTurma)
            .orElseThrow(() -> new EntityNotFoundException("Turma não encontrada"));
        return turma.getAlunos();
    }
}
