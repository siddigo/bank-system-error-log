package com.siddigo.aop;

import com.siddigo.aop.models.Conta;
import com.siddigo.aop.models.ContaCorrente;
import com.siddigo.aop.models.ContaInvestimento;
import com.siddigo.aop.models.ContaPoupanca;

public class App {
    public static void main(String[] args) {
        Conta cc = new ContaCorrente(100);
        Conta cp = new ContaPoupanca(200);
        Conta ci = new ContaInvestimento(300);

        cc.sacar(150);   // saldo insuficiente
        cp.sacar(50);    // saldo ok
        ci.sacar(400);   // saldo insuficiente
    }
}
