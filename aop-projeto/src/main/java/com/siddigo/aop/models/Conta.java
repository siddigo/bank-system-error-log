package com.siddigo.aop.models;

public class Conta {
    private double saldo;

    public Conta(double saldo) {
        this.saldo = saldo;
    }

    public void sacar(double valor) {
        System.out.println("Tentativa de saque: " + valor);
        this.saldo -= valor;
        System.out.println("Novo saldo: " + this.saldo);
    }

    public double getSaldo() {
        return saldo;
    }
}
