package com.gabrielheidrich.api.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "turmas")
public class TurmaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String curso;
    private String periodo;

    @OneToMany(mappedBy = "turma", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<AlunoEntity> alunos = new ArrayList<>();

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getCurso() { return curso; }
    public String getPeriodo() { return periodo; }
    public List<AlunoEntity> getAlunos() { return alunos; }
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCurso(String curso) { this.curso = curso; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
    public void setAlunos(List<AlunoEntity> alunos) { this.alunos = alunos; }
    public void addAluno(AlunoEntity aluno) { aluno.setTurma(this); this.alunos.add(aluno); }
}
