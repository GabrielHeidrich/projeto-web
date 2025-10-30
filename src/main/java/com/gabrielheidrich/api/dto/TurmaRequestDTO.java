package com.gabrielheidrich.api.dto;

import java.util.List;

public class TurmaRequestDTO {
    private String nome;
    private String curso;
    private String periodo;
    private List<AlunoRequestDTO> alunos;

    public String getNome() { return nome; }
    public String getCurso() { return curso; }
    public String getPeriodo() { return periodo; }
    public List<AlunoRequestDTO> getAlunos() { return alunos; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCurso(String curso) { this.curso = curso; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
    public void setAlunos(List<AlunoRequestDTO> alunos) { this.alunos = alunos; }
}
