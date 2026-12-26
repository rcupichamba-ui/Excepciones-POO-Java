package com.mycompany.excepcionespoo22;

class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

public class Cajero {
    public static void retirar(double saldo, double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente para realizar el retiro.");
        }
        System.out.println("Retiro exitoso. Nuevo saldo: " + (saldo - monto));
    }

    public static void main(String[] args) {
        double saldoActual = 100.0;
        double montoRetiro = 150.0;

        try {
            retirar(saldoActual, montoRetiro);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}