package com.gabrielheidrich.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "alunos")
public class AlunoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "turma_id", nullable = false)
    private TurmaEntity turma;

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public TurmaEntity getTurma() { return turma; }
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setTurma(TurmaEntity turma) { this.turma = turma; }
}
