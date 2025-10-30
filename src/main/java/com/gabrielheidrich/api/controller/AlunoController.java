package com.gabrielheidrich.api.controller;

import com.gabrielheidrich.api.entity.AlunoEntity;
import com.gabrielheidrich.api.service.AlunoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    private final AlunoService alunoService;
    public AlunoController(AlunoService alunoService) { this.alunoService = alunoService; }

    @GetMapping("/{idAluno}")
    public ResponseEntity<AlunoEntity> buscarPorId(@PathVariable Long idAluno) {
        return ResponseEntity.ok(alunoService.buscarPorId(idAluno));
    }

    @GetMapping("/search")
    public ResponseEntity<List<AlunoEntity>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(alunoService.buscarPorNome(nome));
    }
}
