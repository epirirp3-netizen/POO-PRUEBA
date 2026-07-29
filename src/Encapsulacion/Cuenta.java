package Encapsulacion;

public class Cuenta {

    private String titular;
    private double saldo;

    public Cuenta(String titular, double saldoInicial) {
        this.titular = titular;

        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
        }
    }

    public void depositar(double monto) {

        if (monto > 0) {
            saldo = saldo + monto;
            System.out.printf("Deposito realizado: Q%.2f%n", monto);
        } else {
            System.out.println("El monto del deposito debe ser mayor que cero.");
        }
    }

    public void retirar(double monto) {

        if (monto <= 0) {
            System.out.println("El monto del retiro debe ser mayor que cero.");
        } else if (monto > saldo) {
            System.out.println("Retiro rechazado: saldo insuficiente.");
        } else {
            saldo = saldo - monto;
            System.out.printf("Retiro realizado: Q%.2f%n", monto);
        }
    }

    public void mostrarSaldo() {
        System.out.println("Titular: " + titular);
        System.out.printf("Saldo actual: Q%.2f%n", saldo);
    }
}