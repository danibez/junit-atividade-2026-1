package com.example;

public class CalculadoraMedia {

    public double calcularMedia(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("O aluno nao pode ser nulo.");
        }

        return (aluno.getNota1() + aluno.getNota2()) / 2.0;
    }

    public SituacaoAluno obterSituacao(Aluno aluno) {
        double media = calcularMedia(aluno);

        if (media >= 7.0) {
            return SituacaoAluno.APROVADO;
        }

        if (media >= 5.0) {
            return SituacaoAluno.RECUPERACAO;
        }

        return SituacaoAluno.REPROVADO;
    }
}