package com.example;

public class ContaBancaria {

    private double saldo;
    private boolean bancoAtivo;

    public ContaBancaria() {
        this.saldo = 0.0;
        this.bancoAtivo = true; // Inicialmente o banco está ativo
    }

    public void ativarBanco() {
        this.bancoAtivo = true;
    }

    public void desativarBanco() {
        this.bancoAtivo = false;
    }

    public void depositar(double valor) {
        if (bancoAtivo) {
            if (valor > 0) {
                saldo += valor;
            }
        } else {
            System.out.println("Banco inativo. Não é possível realizar a operação.");
        }
    }

    public void sacar(double valor) {
        if (bancoAtivo) {
            if (valor > 0 && valor <= saldo) {
                saldo -= valor;
            } else {
                System.out.println("Saldo insuficiente.");
            }
        } else {
            System.out.println("Banco inativo. Não é possível realizar a operação.");
        }
    }

    public double consultarSaldo() {
        if (bancoAtivo) {
            return saldo;
        } else {
            System.out.println("Banco inativo. Não é possível consultar o saldo.");
            return -1;
        }
    }

    public boolean isBancoAtivo() {
        return bancoAtivo;
    }
}

