package com.gabrielheidrich.api.controller;

import com.gabrielheidrich.api.dto.AlunoRequestDTO;
import com.gabrielheidrich.api.dto.TurmaRequestDTO;
import com.gabrielheidrich.api.entity.AlunoEntity;
import com.gabrielheidrich.api.entity.TurmaEntity;
import com.gabrielheidrich.api.service.TurmaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/turmas")
public class TurmaController {
    private final TurmaService turmaService;
    public TurmaController(TurmaService turmaService) { this.turmaService = turmaService; }

    @PostMapping
    public ResponseEntity<TurmaEntity> criarTurmaComAlunos(@RequestBody TurmaRequestDTO dto) {
        return ResponseEntity.ok(turmaService.criarTurmaComAlunos(dto));
    }

    @PostMapping("/{idTurma}")
    public ResponseEntity<List<AlunoEntity>> adicionarVariosAlunos(@PathVariable Long idTurma, @RequestBody List<AlunoRequestDTO> alunosDTO) {
        return ResponseEntity.ok(turmaService.adicionarVariosAlunos(idTurma, alunosDTO));
    }

    @PostMapping("/{idTurma}/aluno")
    public ResponseEntity<AlunoEntity> adicionarUmAluno(@PathVariable Long idTurma, @RequestBody AlunoRequestDTO alunoDTO) {
        return ResponseEntity.ok(turmaService.adicionarUmAluno(idTurma, alunoDTO));
    }

    @GetMapping("/{idTurma}/alunos")
    public ResponseEntity<List<AlunoEntity>> listarAlunosDaTurma(@PathVariable Long idTurma) {
        return ResponseEntity.ok(turmaService.listarAlunosDaTurma(idTurma));
    }
}
