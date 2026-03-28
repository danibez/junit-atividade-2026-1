package com.example;

import java.util.ArrayList;
import java.util.List;

public class CadastroAlunos {

    private final List<Aluno> alunos;
    private final CalculadoraMedia calculadoraMedia;

    public CadastroAlunos() {
        this.alunos = new ArrayList<>();
        this.calculadoraMedia = new CalculadoraMedia();
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("O aluno nao pode ser nulo.");
        }

        alunos.add(aluno);
    }

    public int obterQuantidadeAlunos() {
        return alunos.size();
    }

    public boolean existeAluno(String nome) {
        return alunos.stream()
                .anyMatch(aluno -> aluno.getNome().equalsIgnoreCase(nome));
    }

    public double obterMediaDoAluno(String nome) {
        Aluno aluno = buscarAlunoPorNome(nome);
        return calculadoraMedia.calcularMedia(aluno);
    }

    public SituacaoAluno obterSituacaoDoAluno(String nome) {
        Aluno aluno = buscarAlunoPorNome(nome);
        return calculadoraMedia.obterSituacao(aluno);
    }

    private Aluno buscarAlunoPorNome(String nome) {
        return alunos.stream()
                .filter(aluno -> aluno.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Aluno nao encontrado."));
    }
}