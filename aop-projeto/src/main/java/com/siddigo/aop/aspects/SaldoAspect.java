package com.siddigo.aop.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.JoinPoint;
import com.siddigo.aop.models.Conta;

@Aspect
public class SaldoAspect {

    @Before("execution(void com.siddigo.aop.models.Conta.sacar(double)) && args(valor)")
    public void verificarSaldo(JoinPoint jp, double valor) {
        Conta conta = (Conta) jp.getTarget();
        System.out.println("[Aspect] Verificando saldo antes de sacar " + valor);

        if (conta.getSaldo() < valor) {
            System.out.println("[Aspect] SALDO INSUFICIENTE! Saldo: "
                               + conta.getSaldo() + " < " + valor);
        }
    }
}
