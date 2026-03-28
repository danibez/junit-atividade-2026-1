package com.example;

public class Aluno {

    private final String nome;
    private final double nota1;
    private final double nota2;

    public Aluno(String nome, double nota1, double nota2) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do aluno nao pode ser vazio.");
        }

        if (nota1 < 0 || nota1 > 10 || nota2 < 0 || nota2 > 10) {
            throw new IllegalArgumentException("As notas devem estar entre 0 e 10.");
        }

        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public String getNome() {
        return nome;
    }

    public double getNota1() {
        return nota1;
    }

    public double getNota2() {
        return nota2;
    }
}