package com.devsenior.cgil;

public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void Retirar(double monto) throws SaldoInsufienteException {
        if (monto > saldo) {
            throw new SaldoInsufienteException("Saldo insuficiente para retirar." + monto);
        }
        saldo -= monto;
        System.out.println("Retiro exitoso. Saldo actual: " + saldo);
    }
}
